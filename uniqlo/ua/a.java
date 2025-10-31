package ua;

import ag.x;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.r;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* loaded from: classes.dex */
public final class a extends gb.a {

    @NonNull
    public static final Parcelable.Creator<a> CREATOR = new d();

    /* renamed from: a, reason: collision with root package name */
    public final int f32468a;

    /* renamed from: b, reason: collision with root package name */
    public final long f32469b;

    /* renamed from: c, reason: collision with root package name */
    public final String f32470c;

    /* renamed from: d, reason: collision with root package name */
    public final int f32471d;

    /* renamed from: e, reason: collision with root package name */
    public final int f32472e;

    /* renamed from: f, reason: collision with root package name */
    public final String f32473f;

    public a(int i10, long j10, String str, int i11, int i12, String str2) {
        this.f32468a = i10;
        this.f32469b = j10;
        r.j(str);
        this.f32470c = str;
        this.f32471d = i11;
        this.f32472e = i12;
        this.f32473f = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        a aVar = (a) obj;
        if (this.f32468a != aVar.f32468a || this.f32469b != aVar.f32469b || !p.a(this.f32470c, aVar.f32470c) || this.f32471d != aVar.f32471d || this.f32472e != aVar.f32472e || !p.a(this.f32473f, aVar.f32473f)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f32468a), Long.valueOf(this.f32469b), this.f32470c, Integer.valueOf(this.f32471d), Integer.valueOf(this.f32472e), this.f32473f});
    }

    @NonNull
    public final String toString() {
        String str;
        int i10 = this.f32471d;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        str = "UNKNOWN";
                    } else {
                        str = "RENAMED_TO";
                    }
                } else {
                    str = "RENAMED_FROM";
                }
            } else {
                str = "REMOVED";
            }
        } else {
            str = "ADDED";
        }
        StringBuilder sb2 = new StringBuilder("AccountChangeEvent {accountName = ");
        x.m(sb2, this.f32470c, ", changeType = ", str, ", changeData = ");
        sb2.append(this.f32473f);
        sb2.append(", eventIndex = ");
        return a0.f.k(sb2, this.f32472e, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.g(parcel, 1, this.f32468a);
        gb.b.j(parcel, 2, this.f32469b);
        gb.b.m(parcel, 3, this.f32470c, false);
        gb.b.g(parcel, 4, this.f32471d);
        gb.b.g(parcel, 5, this.f32472e);
        gb.b.m(parcel, 6, this.f32473f, false);
        gb.b.s(r10, parcel);
    }
}
