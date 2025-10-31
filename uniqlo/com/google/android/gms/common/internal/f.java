package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class f extends gb.a {

    @NonNull
    public static final Parcelable.Creator<f> CREATOR = new e1();

    /* renamed from: a, reason: collision with root package name */
    public final t f8701a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f8702b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f8703c;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f8704d;

    /* renamed from: e, reason: collision with root package name */
    public final int f8705e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f8706f;

    public f(@NonNull t tVar, boolean z10, boolean z11, int[] iArr, int i10, int[] iArr2) {
        this.f8701a = tVar;
        this.f8702b = z10;
        this.f8703c = z11;
        this.f8704d = iArr;
        this.f8705e = i10;
        this.f8706f = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.l(parcel, 1, this.f8701a, i10, false);
        gb.b.a(parcel, 2, this.f8702b);
        gb.b.a(parcel, 3, this.f8703c);
        gb.b.h(parcel, 4, this.f8704d, false);
        gb.b.g(parcel, 5, this.f8705e);
        gb.b.h(parcel, 6, this.f8706f, false);
        gb.b.s(r10, parcel);
    }
}
