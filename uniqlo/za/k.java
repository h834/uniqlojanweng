package za;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-auth@@20.7.0 */
/* loaded from: classes.dex */
public final class k extends gb.a {

    @NonNull
    public static final Parcelable.Creator<k> CREATOR = new c0();

    /* renamed from: a, reason: collision with root package name */
    public final String f38258a;

    /* renamed from: b, reason: collision with root package name */
    public final String f38259b;

    /* renamed from: c, reason: collision with root package name */
    public final String f38260c;

    /* renamed from: d, reason: collision with root package name */
    public final String f38261d;

    /* renamed from: e, reason: collision with root package name */
    public final Uri f38262e;

    /* renamed from: f, reason: collision with root package name */
    public final String f38263f;

    /* renamed from: i, reason: collision with root package name */
    public final String f38264i;

    /* renamed from: p, reason: collision with root package name */
    public final String f38265p;

    /* renamed from: q, reason: collision with root package name */
    public final tb.l f38266q;

    public k(String str, String str2, String str3, String str4, Uri uri, String str5, String str6, String str7, tb.l lVar) {
        com.google.android.gms.common.internal.r.f(str);
        this.f38258a = str;
        this.f38259b = str2;
        this.f38260c = str3;
        this.f38261d = str4;
        this.f38262e = uri;
        this.f38263f = str5;
        this.f38264i = str6;
        this.f38265p = str7;
        this.f38266q = lVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (!com.google.android.gms.common.internal.p.a(this.f38258a, kVar.f38258a) || !com.google.android.gms.common.internal.p.a(this.f38259b, kVar.f38259b) || !com.google.android.gms.common.internal.p.a(this.f38260c, kVar.f38260c) || !com.google.android.gms.common.internal.p.a(this.f38261d, kVar.f38261d) || !com.google.android.gms.common.internal.p.a(this.f38262e, kVar.f38262e) || !com.google.android.gms.common.internal.p.a(this.f38263f, kVar.f38263f) || !com.google.android.gms.common.internal.p.a(this.f38264i, kVar.f38264i) || !com.google.android.gms.common.internal.p.a(this.f38265p, kVar.f38265p) || !com.google.android.gms.common.internal.p.a(this.f38266q, kVar.f38266q)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f38258a, this.f38259b, this.f38260c, this.f38261d, this.f38262e, this.f38263f, this.f38264i, this.f38265p, this.f38266q});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.m(parcel, 1, this.f38258a, false);
        gb.b.m(parcel, 2, this.f38259b, false);
        gb.b.m(parcel, 3, this.f38260c, false);
        gb.b.m(parcel, 4, this.f38261d, false);
        gb.b.l(parcel, 5, this.f38262e, i10, false);
        gb.b.m(parcel, 6, this.f38263f, false);
        gb.b.m(parcel, 7, this.f38264i, false);
        gb.b.m(parcel, 8, this.f38265p, false);
        gb.b.l(parcel, 9, this.f38266q, i10, false);
        gb.b.s(r10, parcel);
    }
}
