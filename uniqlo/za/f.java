package za;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-auth@@20.7.0 */
/* loaded from: classes.dex */
public final class f extends gb.a {

    @NonNull
    public static final Parcelable.Creator<f> CREATOR = new t();

    /* renamed from: a, reason: collision with root package name */
    public final String f38247a;

    /* renamed from: b, reason: collision with root package name */
    public final String f38248b;

    /* renamed from: c, reason: collision with root package name */
    public final String f38249c;

    /* renamed from: d, reason: collision with root package name */
    public final String f38250d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f38251e;

    /* renamed from: f, reason: collision with root package name */
    public final int f38252f;

    public f(String str, int i10, String str2, String str3, String str4, boolean z10) {
        com.google.android.gms.common.internal.r.j(str);
        this.f38247a = str;
        this.f38248b = str2;
        this.f38249c = str3;
        this.f38250d = str4;
        this.f38251e = z10;
        this.f38252f = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (!com.google.android.gms.common.internal.p.a(this.f38247a, fVar.f38247a) || !com.google.android.gms.common.internal.p.a(this.f38250d, fVar.f38250d) || !com.google.android.gms.common.internal.p.a(this.f38248b, fVar.f38248b) || !com.google.android.gms.common.internal.p.a(Boolean.valueOf(this.f38251e), Boolean.valueOf(fVar.f38251e)) || this.f38252f != fVar.f38252f) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f38247a, this.f38248b, this.f38250d, Boolean.valueOf(this.f38251e), Integer.valueOf(this.f38252f)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.m(parcel, 1, this.f38247a, false);
        gb.b.m(parcel, 2, this.f38248b, false);
        gb.b.m(parcel, 3, this.f38249c, false);
        gb.b.m(parcel, 4, this.f38250d, false);
        gb.b.a(parcel, 5, this.f38251e);
        gb.b.g(parcel, 6, this.f38252f);
        gb.b.s(r10, parcel);
    }
}
