package com.google.firebase.auth;

import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.r;
import com.google.firebase.FirebaseException;

/* compiled from: com.google.firebase:firebase-auth-interop@@20.0.0 */
/* loaded from: classes2.dex */
public class FirebaseAuthException extends FirebaseException {

    /* renamed from: a, reason: collision with root package name */
    public final String f9854a;

    public FirebaseAuthException(@NonNull String str, @NonNull String str2) {
        super(str2);
        r.f(str);
        this.f9854a = str;
    }
}
