package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.k;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class g extends gb.a {

    @NonNull
    public static final Parcelable.Creator<g> CREATOR = new f1();

    /* renamed from: w, reason: collision with root package name */
    public static final Scope[] f8708w = new Scope[0];

    /* renamed from: x, reason: collision with root package name */
    public static final fb.d[] f8709x = new fb.d[0];

    /* renamed from: a, reason: collision with root package name */
    public final int f8710a;

    /* renamed from: b, reason: collision with root package name */
    public final int f8711b;

    /* renamed from: c, reason: collision with root package name */
    public final int f8712c;

    /* renamed from: d, reason: collision with root package name */
    public String f8713d;

    /* renamed from: e, reason: collision with root package name */
    public IBinder f8714e;

    /* renamed from: f, reason: collision with root package name */
    public Scope[] f8715f;

    /* renamed from: i, reason: collision with root package name */
    public Bundle f8716i;

    /* renamed from: p, reason: collision with root package name */
    public Account f8717p;

    /* renamed from: q, reason: collision with root package name */
    public fb.d[] f8718q;

    /* renamed from: r, reason: collision with root package name */
    public fb.d[] f8719r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f8720s;

    /* renamed from: t, reason: collision with root package name */
    public final int f8721t;
    public boolean u;

    /* renamed from: v, reason: collision with root package name */
    public final String f8722v;

    public g(int i10, int i11, int i12, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, fb.d[] dVarArr, fb.d[] dVarArr2, boolean z10, int i13, boolean z11, String str2) {
        k m1Var;
        scopeArr = scopeArr == null ? f8708w : scopeArr;
        bundle = bundle == null ? new Bundle() : bundle;
        fb.d[] dVarArr3 = f8709x;
        dVarArr = dVarArr == null ? dVarArr3 : dVarArr;
        dVarArr2 = dVarArr2 == null ? dVarArr3 : dVarArr2;
        this.f8710a = i10;
        this.f8711b = i11;
        this.f8712c = i12;
        if ("com.google.android.gms".equals(str)) {
            this.f8713d = "com.google.android.gms";
        } else {
            this.f8713d = str;
        }
        if (i10 < 2) {
            Account account2 = null;
            if (iBinder != null) {
                int i14 = k.a.f8755a;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                if (queryLocalInterface instanceof k) {
                    m1Var = (k) queryLocalInterface;
                } else {
                    m1Var = new m1(iBinder);
                }
                int i15 = a.f8672b;
                if (m1Var != null) {
                    long clearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        try {
                            account2 = m1Var.zzb();
                        } catch (RemoteException unused) {
                            Log.w("AccountAccessor", "Remote account accessor probably died");
                        }
                    } finally {
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                    }
                }
            }
            this.f8717p = account2;
        } else {
            this.f8714e = iBinder;
            this.f8717p = account;
        }
        this.f8715f = scopeArr;
        this.f8716i = bundle;
        this.f8718q = dVarArr;
        this.f8719r = dVarArr2;
        this.f8720s = z10;
        this.f8721t = i13;
        this.u = z11;
        this.f8722v = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        f1.a(this, parcel, i10);
    }
}
