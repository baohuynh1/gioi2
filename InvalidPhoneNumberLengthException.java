class InvalidPhoneNumberLengthException extends Exception {

    public InvalidPhoneNumberLengthException(String message) {
        super(message);
    }

    /**
     * Kiểm tra tính hợp lệ của số điện thoại.
     * Ném ra ngoại lệ nếu:
     *   - Chứa ký tự không phải số
     *   - Độ dài không phải 10 ký tự
     *   - Không bắt đầu bằng 0
     */
    public static void validate(String phone) throws InvalidPhoneNumberLengthException {
        // Kiểm tra ký tự không hợp lệ (chỉ cho phép chữ số)
        for (char c : phone.toCharArray()) {
            if (!Character.isDigit(c)) {
                throw new InvalidPhoneNumberLengthException(
                        "Chứa ký tự không hợp lệ: '" + c + "'");
            }
        }

        // Kiểm tra độ dài phải đúng 10 chữ số
        if (phone.length() != 10) {
            throw new InvalidPhoneNumberLengthException(
                    "Sai độ dài: " + phone.length() + " ký tự (yêu cầu 10)");
        }

        // Kiểm tra bắt đầu bằng số 0
        if (!phone.startsWith("0")) {
            throw new InvalidPhoneNumberLengthException(
                    "Không bắt đầu bằng số 0");
        }
    }
}