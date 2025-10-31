package com.google.firebase.messaging;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledExecutorService;
import java.util.regex.Pattern;

/* compiled from: TopicsStore.java */
/* loaded from: classes2.dex */
public final class f0 {

    /* renamed from: b, reason: collision with root package name */
    public static WeakReference<f0> f9990b;

    /* renamed from: a, reason: collision with root package name */
    public b0 f9991a;

    public f0(SharedPreferences sharedPreferences, ScheduledExecutorService scheduledExecutorService) {
    }

    public final synchronized e0 a() {
        String peek;
        e0 e0Var;
        b0 b0Var = this.f9991a;
        synchronized (b0Var.f9969d) {
            peek = b0Var.f9969d.peek();
        }
        Pattern pattern = e0.f9985d;
        if (!TextUtils.isEmpty(peek)) {
            String[] split = peek.split("!", -1);
            if (split.length == 2) {
                e0Var = new e0(split[0], split[1]);
            }
        }
        e0Var = null;
        return e0Var;
    }
}
