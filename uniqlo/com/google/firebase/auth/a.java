package com.google.firebase.auth;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.internal.p002firebaseauthapi.zzabj;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import pe.f;
import qe.d0;
import qe.n0;
import qe.v0;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class a extends d0<Object> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f9855a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f9856b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ pe.d f9857c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f9858d;

    public a(FirebaseAuth firebaseAuth, boolean z10, f fVar, pe.d dVar) {
        this.f9855a = z10;
        this.f9856b = fVar;
        this.f9857c = dVar;
        this.f9858d = firebaseAuth;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [qe.n0, com.google.firebase.auth.FirebaseAuth$d] */
    @Override // qe.d0
    public final Task<Object> b(String str) {
        if (TextUtils.isEmpty(str)) {
            Log.i("FirebaseAuth", "Email link login/reauth with empty reCAPTCHA token");
        } else {
            Log.i("FirebaseAuth", "Got reCAPTCHA token for login/reauth with email link");
        }
        boolean z10 = this.f9855a;
        FirebaseAuth firebaseAuth = this.f9858d;
        if (z10) {
            zzabj zzabjVar = firebaseAuth.f9834e;
            fe.f fVar = firebaseAuth.f9830a;
            f fVar2 = this.f9856b;
            r.j(fVar2);
            return zzabjVar.zzb(fVar, fVar2, this.f9857c, str, (n0) new FirebaseAuth.d());
        }
        zzabj zzabjVar2 = firebaseAuth.f9834e;
        FirebaseAuth.c cVar = new FirebaseAuth.c();
        return zzabjVar2.zza(firebaseAuth.f9830a, this.f9857c, str, (v0) cVar);
    }
}
