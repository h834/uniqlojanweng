package tb;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.fido.fido2.api.common.TokenBinding;
import com.google.android.gms.fido.fido2.api.common.zzax;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* loaded from: classes.dex */
public final class m extends pe.m {

    @NonNull
    public static final Parcelable.Creator<m> CREATOR = new h0();

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final byte[] f31622a;

    /* renamed from: b, reason: collision with root package name */
    public final Double f31623b;

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final String f31624c;

    /* renamed from: d, reason: collision with root package name */
    public final List f31625d;

    /* renamed from: e, reason: collision with root package name */
    public final Integer f31626e;

    /* renamed from: f, reason: collision with root package name */
    public final TokenBinding f31627f;

    /* renamed from: i, reason: collision with root package name */
    public final n0 f31628i;

    /* renamed from: p, reason: collision with root package name */
    public final a f31629p;

    /* renamed from: q, reason: collision with root package name */
    public final Long f31630q;

    public m(@NonNull byte[] bArr, Double d5, @NonNull String str, ArrayList arrayList, Integer num, TokenBinding tokenBinding, String str2, a aVar, Long l10) {
        com.google.android.gms.common.internal.r.j(bArr);
        this.f31622a = bArr;
        this.f31623b = d5;
        com.google.android.gms.common.internal.r.j(str);
        this.f31624c = str;
        this.f31625d = arrayList;
        this.f31626e = num;
        this.f31627f = tokenBinding;
        this.f31630q = l10;
        if (str2 != null) {
            try {
                this.f31628i = n0.zza(str2);
            } catch (zzax e10) {
                throw new IllegalArgumentException(e10);
            }
        } else {
            this.f31628i = null;
        }
        this.f31629p = aVar;
    }

    public final boolean equals(@NonNull Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (Arrays.equals(this.f31622a, mVar.f31622a) && com.google.android.gms.common.internal.p.a(this.f31623b, mVar.f31623b) && com.google.android.gms.common.internal.p.a(this.f31624c, mVar.f31624c)) {
            List list = this.f31625d;
            List list2 = mVar.f31625d;
            if (((list == null && list2 == null) || (list != null && list2 != null && list.containsAll(list2) && list2.containsAll(list))) && com.google.android.gms.common.internal.p.a(this.f31626e, mVar.f31626e) && com.google.android.gms.common.internal.p.a(this.f31627f, mVar.f31627f) && com.google.android.gms.common.internal.p.a(this.f31628i, mVar.f31628i) && com.google.android.gms.common.internal.p.a(this.f31629p, mVar.f31629p) && com.google.android.gms.common.internal.p.a(this.f31630q, mVar.f31630q)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.f31622a)), this.f31623b, this.f31624c, this.f31625d, this.f31626e, this.f31627f, this.f31628i, this.f31629p, this.f31630q});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        String n0Var;
        int r10 = gb.b.r(20293, parcel);
        gb.b.d(parcel, 2, this.f31622a, false);
        gb.b.e(parcel, 3, this.f31623b);
        gb.b.m(parcel, 4, this.f31624c, false);
        gb.b.q(parcel, 5, this.f31625d, false);
        gb.b.i(parcel, 6, this.f31626e);
        gb.b.l(parcel, 7, this.f31627f, i10, false);
        n0 n0Var2 = this.f31628i;
        if (n0Var2 == null) {
            n0Var = null;
        } else {
            n0Var = n0Var2.toString();
        }
        gb.b.m(parcel, 8, n0Var, false);
        gb.b.l(parcel, 9, this.f31629p, i10, false);
        gb.b.k(parcel, 10, this.f31630q);
        gb.b.s(r10, parcel);
    }
}
