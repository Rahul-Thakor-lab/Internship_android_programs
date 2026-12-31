//============This is static constatnt java file.
//============It store information about    database,sharedPreferences file, tables
package com.example.android_programs;

public class C {

    final static String _SharedPref_File="UserData";
    final static String _Key_Id="ID";
    final static String _Key_Name="NAME";
    final static String _Key_Email="EMAIL";
    final static String _Key_Mobile="MOBILE";
    final static String _Key_Password="PASSWORD";


    final static String _Db="userDB";
//    User Table
    final static String _Table_Users="USERS";
    final static String _Field_UserId="ID";
    final static String _Field_UserName="NAME";
    final static String _Field_UserEmail="EMAIL";
    final static String _Field_UserMobile="MOBILE";
    final static String _Field_UserPassword="PASSWORD";

//  Category Table
    final static String _Table_Category="CATEGORY";
    final static String _Field_CategoryId="CATEGORY_ID";
    final static String _Field_CategoryName="CATEGORY_NAME";
    final static String _Field_CategoryImage="CATEGORY_IMAGE";

//    SubCategory Table
    final static String _Table_SubCategory="SUBCATEGORY";
    final static String _Field_SubCategoryId="SUBCATEGORY_ID";
    final static String _Field_SubCategoryName="SUBCATEGORY_NAME";
    final static String _Field_SubCategoryImage="SUBCATEGORY_IMAGE";

//    Products Table
    final static String _Table_Products="PRODUCTS";
    final static String _Field_ProductId="PRODUCT_ID";
    final static String _Field_ProductName="PRODUCT_NAME";
    final static String _Field_ProductImage="PRODUCT_IMAGE";
    final static String _Field_ProductDescription="PRODUCT_DESCRIPTION";
    final static String _Field_ProductOrignalPrice="PRODUCT_ORIGNAL_PRICE";
    final static String _Field_ProductDiscountPrice="PRODUCT_DISCOUNT_PRICE";
}
