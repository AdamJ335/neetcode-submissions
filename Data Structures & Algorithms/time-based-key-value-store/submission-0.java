class TimeMap {
    private static class Entry {
        int timestamp;
        String value;

        Entry(int timestamp, String value) {
            this.timestamp = timestamp;
            this.value = value;
        }
    }

    private final Map<String, List<Entry>> store;

    public TimeMap() {
        this.store = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        store.computeIfAbsent(key, k -> new ArrayList<>())
            .add(new Entry(timestamp, value));
    }
    
    public String get(String key, int timestamp) {
        String result = "";
        List<Entry> entries = store.get(key);
        if (entries == null) {
            return result;
        }
        int left = 0;
        int right = entries.size() - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            Entry current = entries.get(mid);
            if (current.timestamp <= timestamp) {
                result = current.value;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        
        return result;
    }
}
