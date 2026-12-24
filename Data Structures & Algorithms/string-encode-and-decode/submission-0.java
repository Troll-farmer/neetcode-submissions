

public class Solution {

    public String encode(List<String> strs) {
        StringBuilder encoded = new StringBuilder();

        for (String s : strs) {
            encoded.append(s.length()).append("#").append(s);
        }

        return encoded.toString();
    }

    public List<String> decode(String encoded_string) {
        List<String> decoded = new ArrayList<>();

        int i = 0;

        while (i < encoded_string.length()) {
            int j = i;

            // Find the delimiter
            while (encoded_string.charAt(j) != '#') {
                j++;
            }

            // Get the string length
            int length = Integer.parseInt(
                encoded_string.substring(i, j)
            );

            // Extract the original string
            String word = encoded_string.substring(
                j + 1, j + 1 + length
            );

            decoded.add(word);

            // Move to the next string
            i = j + 1 + length;
        }

        return decoded;
    }
}

