#!/bin/bash

# bilingualize-comments.sh - Script to add Chinese translations to Java comments
# Usage: ./scripts/bilingualize-comments.sh

set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
PROJECT_ROOT="$(cd "$SCRIPT_DIR/.." && pwd)"

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

log_info() {
    echo -e "${GREEN}[INFO]${NC} $1"
}

log_warn() {
    echo -e "${YELLOW}[WARN]${NC} $1"
}

log_error() {
    echo -e "${RED}[ERROR]${NC} $1"
}

log_debug() {
    echo -e "${BLUE}[DEBUG]${NC} $1"
}

# Function to check if a comment already contains Chinese characters
contains_chinese() {
    local text="$1"
    if echo "$text" | grep -q "[\u4e00-\u9fff]"; then
        return 0
    else
        return 1
    fi
}

# Function to translate English text to Chinese (placeholder for actual translation)
translate_to_chinese() {
    local english_text="$1"
    
    # Basic translation mappings for common terms
    case "$english_text" in
        *"This method implements"*)
            echo "此方法实现了"
            ;;
        *"Generic Quick Sort"*)
            echo "通用快速排序"
            ;;
        *"The array to be sorted"*)
            echo "待排序的数组"
            ;;
        *"Sorts the array in increasing order"*)
            echo "按递增顺序对数组进行排序"
            ;;
        *"The sorting process"*)
            echo "排序过程"
            ;;
        *"The first index of an array"*)
            echo "数组的第一个索引"
            ;;
        *"The last index of an array"*)
            echo "数组的最后一个索引"
            ;;
        *"Randomize the array to avoid the basically ordered sequences"*)
            echo "随机化数组以避免基本有序的序列"
            ;;
        *"the partition index of the array"*)
            echo "数组的分区索引"
            ;;
        *"This method finds the partition index for an array"*)
            echo "此方法为数组查找分区索引"
            ;;
        *"Finds the partition index of an array"*)
            echo "查找数组的分区索引"
            ;;
        *"Sort Algorithm"*)
            echo "排序算法"
            ;;
        *"Utility class for sorting"*)
            echo "排序工具类"
            ;;
        *"Swaps two elements in an array"*)
            echo "交换数组中的两个元素"
            ;;
        *"Checks if first element is less than second element"*)
            echo "检查第一个元素是否小于第二个元素"
            ;;
        *"Test class for"*)
            echo "测试类，用于"
            ;;
        *"Unit tests for"*)
            echo "单元测试，用于"
            ;;
        *)
            # For unknown text, provide a generic translation
            echo "翻译：$english_text"
            ;;
    esac
}

# Function to process a single Java file
process_java_file() {
    local file_path="$1"
    local temp_file="${file_path}.tmp"
    
    log_debug "Processing file: $file_path"
    
    # Create a backup
    cp "$file_path" "$temp_file"
    
    # Process the file line by line
    local in_javadoc=false
    local in_block_comment=false
    local line_number=0
    
    while IFS= read -r line; do
        ((line_number++))
        
        # Skip if line already contains Chinese
        if contains_chinese "$line"; then
            echo "$line" >> "${file_path}.new"
            continue
        fi
        
        # Check for Javadoc start
        if [[ "$line" =~ ^[[:space:]]*/\*\* ]]; then
            in_javadoc=true
            echo "$line" >> "${file_path}.new"
            continue
        fi
        
        # Check for block comment start
        if [[ "$line" =~ ^[[:space:]]*/\* ]] && ! [[ "$line" =~ \*\*/ ]]; then
            in_block_comment=true
            echo "$line" >> "${file_path}.new"
            continue
        fi
        
        # Check for comment end
        if [[ "$line" =~ \*/[[:space:]]*$ ]]; then
            if [[ "$in_javadoc" == true ]]; then
                in_javadoc=false
            elif [[ "$in_block_comment" == true ]]; then
                in_block_comment=false
            fi
            echo "$line" >> "${file_path}.new"
            continue
        fi
        
        # Process lines inside comments
        if [[ "$in_javadoc" == true ]] || [[ "$in_block_comment" == true ]]; then
            # Extract comment content (remove * and leading whitespace)
            local comment_content=$(echo "$line" | sed 's/^[[:space:]]*\*[[:space:]]*//' | sed 's/^[[:space:]]*//')
            
            # Skip empty lines or lines with only @tags
            if [[ -z "$comment_content" ]] || [[ "$comment_content" =~ ^@[a-zA-Z] ]]; then
                echo "$line" >> "${file_path}.new"
                continue
            fi
            
            # Translate the content
            local chinese_translation=$(translate_to_chinese "$comment_content")
            
            # Output original line
            echo "$line" >> "${file_path}.new"
            
            # Add Chinese translation
            local leading_whitespace=$(echo "$line" | sed 's/[^[:space:]].*//' )
            echo "${leading_whitespace} * $chinese_translation" >> "${file_path}.new"
        else
            # Process inline comments
            if [[ "$line" =~ // ]]; then
                local before_comment="${line%%// *}"
                local comment_part="${line#*// }"
                
                if ! contains_chinese "$comment_part"; then
                    local chinese_translation=$(translate_to_chinese "$comment_part")
                    echo "$before_comment// $comment_part // $chinese_translation" >> "${file_path}.new"
                else
                    echo "$line" >> "${file_path}.new"
                fi
            else
                echo "$line" >> "${file_path}.new"
            fi
        fi
    done < "$file_path"
    
    # Replace original file if changes were made
    if [[ -f "${file_path}.new" ]]; then
        mv "${file_path}.new" "$file_path"
        log_info "Updated: $file_path"
    else
        log_warn "No changes made to: $file_path"
    fi
    
    # Clean up
    rm -f "$temp_file"
}

# Main processing function
process_all_java_files() {
    local java_files=()
    
    log_info "Finding all Java files..."
    
    # Find all Java files in src/main and src/test
    while IFS= read -r -d '' file; do
        java_files+=("$file")
    done < <(find "$PROJECT_ROOT/src" -name "*.java" -type f -print0)
    
    log_info "Found ${#java_files[@]} Java files to process"
    
    local processed=0
    local updated=0
    
    for java_file in "${java_files[@]}"; do
        ((processed++))
        
        if ((processed % 10 == 0)); then
            log_info "Progress: $processed/${#java_files[@]} files processed"
        fi
        
        # Check if file already has Chinese comments
        if grep -q "[\u4e00-\u9fff]" "$java_file" 2>/dev/null; then
            log_debug "Skipping $java_file (already contains Chinese)"
            continue
        fi
        
        process_java_file "$java_file"
        ((updated++))
    done
    
    log_info "Processing completed!"
    log_info "Total files processed: $processed"
    log_info "Files updated: $updated"
}

# Validate UTF-8 encoding in Maven configuration
validate_utf8_config() {
    local pom_file="$PROJECT_ROOT/pom.xml"
    
    log_info "Validating UTF-8 configuration in pom.xml..."
    
    if ! grep -q "UTF-8" "$pom_file"; then
        log_warn "UTF-8 encoding not found in pom.xml. Please ensure proper UTF-8 configuration."
    else
        log_info "UTF-8 configuration found in pom.xml"
    fi
}

# Main execution
main() {
    log_info "Starting bilingual comment processing..."
    
    # Validate UTF-8 configuration
    validate_utf8_config
    
    # Process all Java files
    process_all_java_files
    
    log_info "Bilingual comment processing completed successfully!"
}

# Run main function
main "$@"