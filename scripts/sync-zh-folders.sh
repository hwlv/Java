#!/bin/bash

# sync-zh-folders.sh - Idempotent script to create Chinese-named directories
# Usage: ./scripts/sync-zh-folders.sh

set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
PROJECT_ROOT="$(cd "$SCRIPT_DIR/.." && pwd)"
MODULE_MAP_FILE="$PROJECT_ROOT/i18n/module-map.zh-CN.json"

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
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

# Check if jq is available
if ! command -v jq &> /dev/null; then
    log_error "jq is required but not installed. Please install jq to continue."
    exit 1
fi

# Check if module map exists
if [[ ! -f "$MODULE_MAP_FILE" ]]; then
    log_error "Module map file not found: $MODULE_MAP_FILE"
    exit 1
fi

# Function to create Chinese directory with README
create_chinese_dir() {
    local base_dir="$1"
    local module_name="$2"
    local chinese_name="$3"
    
    local target_dir="$base_dir/$chinese_name"
    local readme_file="$target_dir/README.md"
    
    if [[ -d "$target_dir" ]]; then
        log_warn "Directory already exists: $target_dir"
        return 0
    fi
    
    log_info "Creating directory: $target_dir"
    mkdir -p "$target_dir"
    
    # Create README.md if it doesn't exist
    if [[ ! -f "$readme_file" ]]; then
        cat > "$readme_file" << EOF
# $chinese_name

## 模块映射 (Module Mapping)

This directory provides Chinese language discoverability for the \`$module_name\` module.

本目录为 \`$module_name\` 模块提供中文语言的可发现性。

### 说明 (Description)

- **English Name**: \`$module_name\`
- **中文名称 (Chinese Name)**: \`$chinese_name\`
- **实际代码位置 (Actual Code Location)**: \`../$module_name/\`

### 使用方式 (Usage)

The actual algorithm implementations are located in the parent directory \`../$module_name/\`.

实际的算法实现位于父目录 \`../$module_name/\` 中。

This directory serves as a navigation aid for Chinese-speaking developers to easily locate relevant modules.

此目录作为导航辅助工具，帮助中文开发者轻松定位相关模块。
EOF
        log_info "Created README: $readme_file"
    fi
}

# Process main source directories
log_info "Processing main source directories..."
main_base_dir="$PROJECT_ROOT/src/main/java/com/thealgorithms"
test_base_dir="$PROJECT_ROOT/src/test/java/com/thealgorithms"

# Read module mappings and create directories
jq -r 'to_entries[] | "\(.key) \(.value)"' "$MODULE_MAP_FILE" | while read -r module_name chinese_name; do
    if [[ -n "$module_name" && -n "$chinese_name" ]]; then
        # Create directory in main source
        if [[ -d "$main_base_dir/$module_name" ]]; then
            create_chinese_dir "$main_base_dir" "$module_name" "$chinese_name"
        else
            log_warn "Main source module not found: $module_name"
        fi
        
        # Create directory in test source
        if [[ -d "$test_base_dir/$module_name" ]]; then
            create_chinese_dir "$test_base_dir" "$module_name" "$chinese_name"
        else
            log_warn "Test source module not found: $module_name"
        fi
    fi
done

log_info "Chinese directory synchronization completed successfully!"