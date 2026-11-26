/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication1;

/**
 *
 * @author assim
 */
// عاصم العصلاني 

// كلاس User يمثل الكيان الأساسي للمستخدم في النظام (سواء كان طالب مساعدة أو مستجيباً للطوارئ).
// يطبق هذا الكلاس مبدأ الكبسلة (Encapsulation) لحماية البيانات الأساسية للمستخدم.
public class User {
    // الخصائص الأساسية للمستخدم (Attributes)
    protected String name;      // الاسم الكامل للمستخدم
    protected String phone;     // رقم هاتف للتواصل
    protected String userId;    // معرّف فريد للمستخدم لتمييزه في النظام
    protected String email;     // البريد الإلكتروني الخاص بالمستخدم
    protected boolean isActive; // حالة الحساب: true إذا كان فعالاً، false إذا كان موقوفاً

    // بانئ الكلاس (Constructor): لتهيئة كائن المستخدم بالبيانات المدخلة عبر الواجهة الرسومية
    public User(String name, String phone, String userId, String email, boolean isActive) {
        this.name     = name;
        this.phone    = phone;
        this.userId   = userId;
        this.email    = email;
        this.isActive = isActive;
    }

    // الشرط الأول (Condition 1): التحقق من صحة الاسم
    // يتأكد من أن حقل الاسم لا يكون فارغاً
    public static String validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "خطأ: لا يمكن أن يكون الاسم فارغاً. الرجاء إدخال اسمك.";
        }
        return null; // الإدخال صحيح، لا يوجد خطأ
    }

    // الشرط الثاني (Condition 2): التحقق من صحة رقم الهاتف باستخدام (try-catch) للحماية
    public static String validatePhone(String phone) {
        if (phone == null || phone.length() != 10) {
            return "خطأ: يجب أن يتكون رقم الهاتف من 10 أرقام بالضبط.";
        }
        try {
            // التحقق من أن القيمة أرقام فقط وتجنب توقف البرنامج (Exception Handling)
            Long.parseLong(phone); 
            return null; // الإدخال صحيح
        } catch (NumberFormatException e) {
            return "خطأ: رقم الهاتف يجب أن يحتوي على أرقام فقط.";
        }
    }

    // دالة لطباعة وعرض بيانات المستخدم بصيغة نصية مقروءة وواضحة
    @Override
    public String toString() {
        return "User{name='" + name + "', phone='" + phone + "', userId='" + userId +
               "', email='" + email + "', isActive=" + isActive + "}";
    }
}

