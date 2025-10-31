package com.google.firebase.messaging;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* compiled from: SharedPreferencesQueue.java */
/* loaded from: classes2.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public final SharedPreferences f9966a;

    /* renamed from: e, reason: collision with root package name */
    public final Executor f9970e;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayDeque<String> f9969d = new ArrayDeque<>();

    /* renamed from: b, reason: collision with root package name */
    public final String f9967b = "topic_operation_queue";

    /* renamed from: c, reason: collision with root package name */
    public final String f9968c = ",";

    public b0(SharedPreferences sharedPreferences, Executor executor) {
        this.f9966a = sharedPreferences;
        this.f9970e = executor;
    }

    public static b0 a(SharedPreferences sharedPreferences, Executor executor) {
        b0 b0Var = new b0(sharedPreferences, executor);
        synchronized (b0Var.f9969d) {
            b0Var.f9969d.clear();
            String string = b0Var.f9966a.getString(b0Var.f9967b, "");
            if (!TextUtils.isEmpty(string) && string.contains(b0Var.f9968c)) {
                String[] split = string.split(b0Var.f9968c, -1);
                if (split.length == 0) {
                    Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                }
                for (String str : split) {
                    if (!TextUtils.isEmpty(str)) {
                        b0Var.f9969d.add(str);
                    }
                }
            }
        }
        return b0Var;
    }
}
