package com.ashish.Email_API.repository;

public class SwapNumbersRepository {

    public Object swapNumbers(Integer value1, Integer value2) {
        if (value1 == null || value2 == null) {
            return "Invalid input: values cannot be null";
        }
        Integer temp = value1;
        value1 = value2;
        value2 = temp;
        return new Result(value1, value2);
    }

    private class Result {
        private Integer value1;
        private Integer value2;

        public Result(Integer value1, Integer value2) {
            this.value1 = value1;
            this.value2 = value2;
        }

        public Integer getValue1() {
            return value1;
        }

        public Integer getValue2() {
            return value2;
        }
    }
}