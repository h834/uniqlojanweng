package za;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-auth@@20.7.0 */
/* loaded from: classes.dex */
public final class a extends gb.a {

    @NonNull
    public static final Parcelable.Creator<a> CREATOR = new o();

    /* renamed from: a, reason: collision with root package name */
    public final String f38219a;

    /* renamed from: b, reason: collision with root package name */
    public final String f38220b;

    /* renamed from: c, reason: collision with root package name */
    public final String f38221c;

    /* renamed from: d, reason: collision with root package name */
    public final List f38222d;

    /* renamed from: e, reason: collision with root package name */
    public final GoogleSignInAccount f38223e;

    /* renamed from: f, reason: collision with root package name */
    public final PendingIntent f38224f;

    public a(String str, String str2, String str3, @NonNull ArrayList arrayList, GoogleSignInAccount googleSignInAccount, PendingIntent pendingIntent) {
        this.f38219a = str;
        this.f38220b = str2;
        this.f38221c = str3;
        com.google.android.gms.common.internal.r.j(arrayList);
        this.f38222d = arrayList;
        this.f38224f = pendingIntent;
        this.f38223e = googleSignInAccount;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (!com.google.android.gms.common.internal.p.a(this.f38219a, aVar.f38219a) || !com.google.android.gms.common.internal.p.a(this.f38220b, aVar.f38220b) || !com.google.android.gms.common.internal.p.a(this.f38221c, aVar.f38221c) || !com.google.android.gms.common.internal.p.a(this.f38222d, aVar.f38222d) || !com.google.android.gms.common.internal.p.a(this.f38224f, aVar.f38224f) || !com.google.android.gms.common.internal.p.a(this.f38223e, aVar.f38223e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f38219a, this.f38220b, this.f38221c, this.f38222d, this.f38224f, this.f38223e});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.m(parcel, 1, this.f38219a, false);
        gb.b.m(parcel, 2, this.f38220b, false);
        gb.b.m(parcel, 3, this.f38221c, false);
        gb.b.o(parcel, 4, this.f38222d);
        gb.b.l(parcel, 5, this.f38223e, i10, false);
        gb.b.l(parcel, 6, this.f38224f, i10, false);
        gb.b.s(r10, parcel);
    }
}
