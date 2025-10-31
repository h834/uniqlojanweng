package tb;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* loaded from: classes.dex */
public final class l extends gb.a {

    @NonNull
    public static final Parcelable.Creator<l> CREATOR = new e0();

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final String f31614a;

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final String f31615b;

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final byte[] f31616c;

    /* renamed from: d, reason: collision with root package name */
    public final e f31617d;

    /* renamed from: e, reason: collision with root package name */
    public final d f31618e;

    /* renamed from: f, reason: collision with root package name */
    public final com.google.android.gms.fido.fido2.api.common.b f31619f;

    /* renamed from: i, reason: collision with root package name */
    public final b f31620i;

    /* renamed from: p, reason: collision with root package name */
    public final String f31621p;

    public l(@NonNull String str, @NonNull String str2, @NonNull byte[] bArr, e eVar, d dVar, com.google.android.gms.fido.fido2.api.common.b bVar, b bVar2, String str3) {
        boolean z10 = true;
        if ((eVar == null || dVar != null || bVar != null) && ((eVar != null || dVar == null || bVar != null) && (eVar != null || dVar != null || bVar == null))) {
            z10 = false;
        }
        com.google.android.gms.common.internal.r.b(z10);
        this.f31614a = str;
        this.f31615b = str2;
        this.f31616c = bArr;
        this.f31617d = eVar;
        this.f31618e = dVar;
        this.f31619f = bVar;
        this.f31620i = bVar2;
        this.f31621p = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (!com.google.android.gms.common.internal.p.a(this.f31614a, lVar.f31614a) || !com.google.android.gms.common.internal.p.a(this.f31615b, lVar.f31615b) || !Arrays.equals(this.f31616c, lVar.f31616c) || !com.google.android.gms.common.internal.p.a(this.f31617d, lVar.f31617d) || !com.google.android.gms.common.internal.p.a(this.f31618e, lVar.f31618e) || !com.google.android.gms.common.internal.p.a(this.f31619f, lVar.f31619f) || !com.google.android.gms.common.internal.p.a(this.f31620i, lVar.f31620i) || !com.google.android.gms.common.internal.p.a(this.f31621p, lVar.f31621p)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f31614a, this.f31615b, this.f31616c, this.f31618e, this.f31617d, this.f31619f, this.f31620i, this.f31621p});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.m(parcel, 1, this.f31614a, false);
        gb.b.m(parcel, 2, this.f31615b, false);
        gb.b.d(parcel, 3, this.f31616c, false);
        gb.b.l(parcel, 4, this.f31617d, i10, false);
        gb.b.l(parcel, 5, this.f31618e, i10, false);
        gb.b.l(parcel, 6, this.f31619f, i10, false);
        gb.b.l(parcel, 7, this.f31620i, i10, false);
        gb.b.m(parcel, 8, this.f31621p, false);
        gb.b.s(r10, parcel);
    }
}
