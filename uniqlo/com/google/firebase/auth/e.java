package com.google.firebase.auth;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.internal.p002firebaseauthapi.zzabj;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import pe.f;
import qe.d0;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class e extends d0<Object> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f9864a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f9865b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f9866c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f9867d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f9868e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f9869f;

    public e(FirebaseAuth firebaseAuth, String str, boolean z10, f fVar, String str2, String str3) {
        this.f9864a = str;
        this.f9865b = z10;
        this.f9866c = fVar;
        this.f9867d = str2;
        this.f9868e = str3;
        this.f9869f = firebaseAuth;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [qe.n0, com.google.firebase.auth.FirebaseAuth$d] */
    @Override // qe.d0
    public final Task<Object> b(String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        String str2 = this.f9864a;
        if (isEmpty) {
            Log.i("FirebaseAuth", "Logging in as " + str2 + " with empty reCAPTCHA token");
        } else {
            Log.i("FirebaseAuth", "Got reCAPTCHA token for login with email " + str2);
        }
        boolean z10 = this.f9865b;
        FirebaseAuth firebaseAuth = this.f9869f;
        if (z10) {
            zzabj zzabjVar = firebaseAuth.f9834e;
            fe.f fVar = firebaseAuth.f9830a;
            f fVar2 = this.f9866c;
            r.j(fVar2);
            return zzabjVar.zzb(fVar, fVar2, this.f9864a, this.f9867d, this.f9868e, str, new FirebaseAuth.d());
        }
        return firebaseAuth.f9834e.zzb(firebaseAuth.f9830a, this.f9864a, this.f9867d, this.f9868e, str, new FirebaseAuth.c());
    }
}
