package fb;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.p;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class d extends gb.a {

    @NonNull
    public static final Parcelable.Creator<d> CREATOR = new m();

    /* renamed from: a, reason: collision with root package name */
    public final String f13679a;

    /* renamed from: b, reason: collision with root package name */
    @Deprecated
    public final int f13680b;

    /* renamed from: c, reason: collision with root package name */
    public final long f13681c;

    public d(@NonNull String str, int i10, long j10) {
        this.f13679a = str;
        this.f13680b = i10;
        this.f13681c = j10;
    }

    public final long X() {
        long j10 = this.f13681c;
        if (j10 == -1) {
            return this.f13680b;
        }
        return j10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            String str = this.f13679a;
            if (((str != null && str.equals(dVar.f13679a)) || (str == null && dVar.f13679a == null)) && X() == dVar.X()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f13679a, Long.valueOf(X())});
    }

    @NonNull
    public final String toString() {
        p.a aVar = new p.a(this);
        aVar.a(this.f13679a, "name");
        aVar.a(Long.valueOf(X()), "version");
        return aVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.m(parcel, 1, this.f13679a, false);
        gb.b.g(parcel, 2, this.f13680b);
        gb.b.j(parcel, 3, X());
        gb.b.s(r10, parcel);
    }

    public d(@NonNull String str, long j10) {
        this.f13679a = str;
        this.f13681c = j10;
        this.f13680b = -1;
    }
}
