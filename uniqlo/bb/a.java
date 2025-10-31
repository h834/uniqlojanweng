package bb;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.stetho.websocket.CloseCodes;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* loaded from: classes.dex */
public final class a extends gb.a {

    @NonNull
    public static final Parcelable.Creator<a> CREATOR = new c();

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final String f6677a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6678b;

    /* renamed from: c, reason: collision with root package name */
    public final long f6679c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final byte[] f6680d;

    /* renamed from: e, reason: collision with root package name */
    public final int f6681e;

    /* renamed from: f, reason: collision with root package name */
    public final Bundle f6682f;

    public a(int i10, String str, int i11, long j10, byte[] bArr, Bundle bundle) {
        this.f6681e = i10;
        this.f6677a = str;
        this.f6678b = i11;
        this.f6679c = j10;
        this.f6680d = bArr;
        this.f6682f = bundle;
    }

    @NonNull
    public final String toString() {
        return "ProxyRequest[ url: " + this.f6677a + ", method: " + this.f6678b + " ]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.m(parcel, 1, this.f6677a, false);
        gb.b.g(parcel, 2, this.f6678b);
        gb.b.j(parcel, 3, this.f6679c);
        gb.b.d(parcel, 4, this.f6680d, false);
        gb.b.c(parcel, 5, this.f6682f, false);
        gb.b.g(parcel, CloseCodes.NORMAL_CLOSURE, this.f6681e);
        gb.b.s(r10, parcel);
    }
}
