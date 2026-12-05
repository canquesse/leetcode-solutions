use std::collections::HashMap;

impl Solution {
    pub fn length_of_longest_substring(s: String) -> i32 {
        let mut last_seen = HashMap::new();
        let mut left: usize = 0;
        let mut max_length: usize = 0;

        for (right, current) in s.chars().enumerate() {
            let previous = last_seen.get(&current).copied().unwrap_or(0);
            left = left.max(previous);

            last_seen.insert(current, right + 1);
            max_length = max_length.max(right - left + 1);
        }

        max_length as i32
    }
}
