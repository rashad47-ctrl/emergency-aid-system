/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication1;

/**
 *
 * @author assim
 */


import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

// الكلاس الأساسي لتشغيل واجهة المستخدم الرسومية ويمدد كلاس Application الخاص بـ JavaFX
public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        // تحديد عنوان النافذة الرئيسية
        primaryStage.setTitle("نظام إدارة المستخدمين - تسجيل مستخدم جديد");

        // إنشاء تخطيط شبكي (GridPane) لترتيب العناصر في صفوف وأعمدة
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER); // جعل الشبكة في منتصف النافذة
        grid.setHgap(10);              // تحديد الفراغ الأفقي بين العناصر
        grid.setVgap(15);              // تحديد الفراغ العمودي بين العناصر
        grid.setPadding(new Insets(25, 25, 25, 25)); // إضافة هوامش داخلية حول الشبكة

        // عنوان الواجهة الرئيسي داخل النافذة
        Label sceneTitle = new Label("تسجيل مستخدم جديد");
        sceneTitle.setFont(Font.font("Tahoma", FontWeight.BOLD, 20)); // ضبط الخط وحجمه
        grid.add(sceneTitle, 0, 0, 2, 1); // إضافة العنوان (العمود 0، الصف 0، يمتد لعمودين وصاف واحد)

        // إنشاء عناصر إدخال الاسم الكامل
        Label nameLabel = new Label("الاسم الكامل:");
        TextField nameInput = new TextField();
        grid.add(nameLabel, 1, 1); // إضافة التسمية في العمود 1 (جهة اليمين)
        grid.add(nameInput, 0, 1); // إضافة حقل الإدخال في العمود 0 (جهة اليسار)

        // إنشاء عناصر إدخال رقم الهاتف
        Label phoneLabel = new Label("رقم الهاتف:");
        TextField phoneInput = new TextField();
        grid.add(phoneLabel, 1, 2);
        grid.add(phoneInput, 0, 2);

        // إنشاء عناصر إدخال معرّف المستخدم
        Label idLabel = new Label("معرّف المستخدم (ID):");
        TextField idInput = new TextField();
        grid.add(idLabel, 1, 3);
        grid.add(idInput, 0, 3);

        // إنشاء عناصر إدخال البريد الإلكتروني
        Label emailLabel = new Label("البريد الإلكتروني:");
        TextField emailInput = new TextField();
        grid.add(emailLabel, 1, 4);
        grid.add(emailInput, 0, 4);

        // إنشاء زر الحساب وتوسيطه داخل الشبكة
        Button submitBtn = new Button("إنشاء حساب");
        grid.add(submitBtn, 0, 5, 2, 1);
        GridPane.setHalignment(submitBtn, javafx.geometry.HPos.CENTER);

        // نص مخصص لظهور رسائل الخطأ باللون الأحمر أو النجاح باللون الأخضر
        Label messageLabel = new Label();
        messageLabel.setFont(Font.font("Tahoma", FontWeight.NORMAL, 12));
        grid.add(messageLabel, 0, 6, 2, 1);

        // منطقة نصية (TextArea) لعرض الكائن المطبوع بعد إنشائه بنجاح لตรวจสอบ النتائج
        TextArea resultArea = new TextArea();
        resultArea.setEditable(false); // جعلها للقراءة فقط حتى لا يعدل عليها المستخدم
        resultArea.setPrefHeight(80);  // تحديد الارتفاع المفضل للمنطقة النصية
        resultArea.setPromptText("بيانات الكائن المُنشأ ستظهر هنا...");
        
        // استخدام حاوية عمودية (VBox) لجمع الشبكة مع المنطقة النصية السفلية
        VBox root = new VBox(10);
        root.setPadding(new Insets(10));
        root.getChildren().addAll(grid, resultArea);

        // برمجة الأحداث عند الضغط على زر "إنشاء حساب"
        submitBtn.setOnAction(e -> {
            // سحب النصوص المدخلة من قِبل المستخدم في الواجهة
            String name = nameInput.getText();
            String phone = phoneInput.getText();
            String userId = idInput.getText();
            String email = emailInput.getText();
            
            // 1. استدعاء دالة التحقق من الاسم الموجودة بكلاس User
            String nameError = User.validateName(name);
            if (nameError != null) {
                messageLabel.setTextFill(Color.RED); // تلوين الخط بالأحمر في حال وجود خطأ
                messageLabel.setText(nameError);     // عرض نص الخطأ القادم من الكلاس
                return;                              // إيقاف الدالة وعدم الاستمرار
            }

            // 2. استدعاء دالة التحقق من الهاتف الموجودة بكلاس User
            String phoneError = User.validatePhone(phone);
            if (phoneError != null) {
                messageLabel.setTextFill(Color.RED);
                messageLabel.setText(phoneError);
                return;                              // إيقاف الدالة وعدم الاستمرار
            }

            // 3. تحقق إضافي وسريع للتأكد من أن باقي الحقول ليست فارغة
            if (userId.trim().isEmpty() || email.trim().isEmpty()) {
                messageLabel.setTextFill(Color.RED);
                messageLabel.setText("خطأ: يرجى ملء حقول المعرّف والبريد الإلكتروني.");
                return;
            }

            // 4. بناء الكائن (Object) بعد اجتياز كل الشروط بنجاح
            // نمرر القيمة true تلقائياً على أن الحساب نشط في بداية تسجيله
            User newUser = new User(name, phone, userId, email, true);

            // عرض رسالة نجاح العملية للمستخدم
            messageLabel.setTextFill(Color.GREEN); // تلوين النص بالأخضر للنجاح
            messageLabel.setText("تم إنشاء المستخدم بنجاح في النظام!");
            
            // استدعاء دالة toString() الخاصة بكلاس User تلقائياً وعرضها داخل الـ TextArea
            resultArea.setText(newUser.toString());
            
            // تنظيف وإفراغ حقول الإدخال لتجهيزها لعملية تسجيل أخرى
            nameInput.clear();
            phoneInput.clear();
            idInput.clear();
            emailInput.clear();
        });

        // إنشاء المشهد (Scene) وضبط أبعاد النافذة (العرض: 450، الارتفاع: 400)
        Scene scene = new Scene(root, 450, 400);
        primaryStage.setScene(scene); // تركيب المشهد على النافذة
        primaryStage.show();          // إظهار النافذة للمستخدِم
    }

    // الدالة الرئيسية (Main Method) لـ Java والتي تقوم بإطلاق تطبيق الـ JavaFX
    public static void main(String[] args) {
        launch(args);
    }
}