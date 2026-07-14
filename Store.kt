<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android"
    package="com.example.foodorder">

    <uses-permission android:name="android.permission.INTERNET" />

    <application
        android:allowBackup="true"
        android:icon="@drawable/ic_launcher"
        android:label="@string/app_name"
        android:roundIcon="@drawable/ic_launcher_round"
        android:supportsRtl="true"
        android:theme="@style/Theme.FoodOrder"
        android:usesCleartextTraffic="true">

        <activity
            android:name=".ui.activity.MainActivity"
            android:exported="true"
            android:theme="@style/Theme.FoodOrder">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />
                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>

        <activity
            android:name=".ui.activity.StoreDetailActivity"
            android:exported="false"
            android:parentActivityName=".ui.activity.MainActivity" />

        <activity
            android:name=".ui.activity.FoodDetailActivity"
            android:exported="false"
            android:parentActivityName=".ui.activity.StoreDetailActivity" />

        <activity
            android:name=".ui.activity.OrderActivity"
            android:exported="false"
            android:parentActivityName=".ui.activity.StoreDetailActivity" />

        <activity
            android:name=".ui.activity.PaymentActivity"
            android:exported="false"
            android:parentActivityName=".ui.activity.OrderActivity" />

        <activity
            android:name=".ui.activity.OrderListActivity"
            android:exported="false"
            android:parentActivityName=".ui.activity.MainActivity" />

    </application>

</manifest>
