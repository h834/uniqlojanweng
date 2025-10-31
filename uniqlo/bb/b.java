package bb;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.stetho.websocket.CloseCodes;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* loaded from: classes.dex */
public final class b extends gb.a {

    @NonNull
    public static final Parcelable.Creator<b> CREATOR = new d();

    /* renamed from: a, reason: collision with root package name */
    public final int f6683a;

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final PendingIntent f6684b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6685c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final byte[] f6686d;

    /* renamed from: e, reason: collision with root package name */
    public final int f6687e;

    /* renamed from: f, reason: collision with root package name */
    public final Bundle f6688f;

    public b(int i10, int i11, PendingIntent pendingIntent, int i12, Bundle bundle, byte[] bArr) {
        this.f6687e = i10;
        this.f6683a = i11;
        this.f6685c = i12;
        this.f6688f = bundle;
        this.f6686d = bArr;
        this.f6684b = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.g(parcel, 1, this.f6683a);
        gb.b.l(parcel, 2, this.f6684b, i10, false);
        gb.b.g(parcel, 3, this.f6685c);
        gb.b.c(parcel, 4, this.f6688f, false);
        gb.b.d(parcel, 5, this.f6686d, false);
        gb.b.g(parcel, CloseCodes.NORMAL_CLOSURE, this.f6687e);
        gb.b.s(r10, parcel);
    }
}
