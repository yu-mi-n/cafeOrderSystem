package com.example.cafeordersystem.form;

import java.io.Serializable;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class OrderForm implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank(message = "氏名を入力してください。")
    @Size(max = 60, message = "氏名は60文字以内で入力してください。")
    private String customerName;

    @NotBlank(message = "メールアドレスを入力してください。")
    @Email(message = "メールアドレスの形式が正しくありません。")
    @Size(max = 254, message = "メールアドレスは254文字以内で入力してください。")
    private String email;

    @NotBlank(message = "電話番号を入力してください。")
    @Pattern(regexp = "^0[0-9]{9,10}$", message = "電話番号は0から始まる10〜11桁の数字で入力してください。")
    private String phoneNumber;

    public OrderForm() {

    }

    public String getCustomerName() {

        return customerName;
    }

    public void setCustomerName(String customerName) {

        this.customerName = customerName;
    }

    public String getEmail() {

        return email;
    }

    public void setEmail(String email) {

        this.email = email;
    }

    public String getPhoneNumber() {

        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {

        this.phoneNumber = phoneNumber;
    }
}