package za;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-auth@@20.7.0 */
/* loaded from: classes.dex */
public final class l extends gb.a {

    @NonNull
    public static final Parcelable.Creator<l> CREATOR = new e0();

    /* renamed from: a, reason: collision with root package name */
    public final String f38267a;

    /* renamed from: b, reason: collision with root package name */
    public final String f38268b;

    public l(@NonNull String str, @NonNull String str2) {
        if (str != null) {
            String trim = str.trim();
            com.google.android.gms.common.internal.r.g("Account identifier cannot be empty", trim);
            this.f38267a = trim;
            com.google.android.gms.common.internal.r.f(str2);
            this.f38268b = str2;
            return;
        }
        throw new NullPointerException("Account identifier cannot be null");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (!com.google.android.gms.common.internal.p.a(this.f38267a, lVar.f38267a) || !com.google.android.gms.common.internal.p.a(this.f38268b, lVar.f38268b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f38267a, this.f38268b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.m(parcel, 1, this.f38267a, false);
        gb.b.m(parcel, 2, this.f38268b, false);
        gb.b.s(r10, parcel);
    }
}
