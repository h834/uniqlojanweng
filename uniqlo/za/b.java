package za;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: com.google.android.gms:play-services-auth@@20.7.0 */
/* loaded from: classes.dex */
public final class b extends gb.a {

    @NonNull
    public static final Parcelable.Creator<b> CREATOR = new p();

    /* renamed from: a, reason: collision with root package name */
    public final d f38225a;

    /* renamed from: b, reason: collision with root package name */
    public final a f38226b;

    /* renamed from: c, reason: collision with root package name */
    public final String f38227c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f38228d;

    /* renamed from: e, reason: collision with root package name */
    public final int f38229e;

    /* renamed from: f, reason: collision with root package name */
    public final c f38230f;

    /* renamed from: i, reason: collision with root package name */
    public final C0546b f38231i;

    /* compiled from: com.google.android.gms:play-services-auth@@20.7.0 */
    /* loaded from: classes.dex */
    public static final class a extends gb.a {

        @NonNull
        public static final Parcelable.Creator<a> CREATOR = new u();

        /* renamed from: a, reason: collision with root package name */
        public final boolean f38232a;

        /* renamed from: b, reason: collision with root package name */
        public final String f38233b;

        /* renamed from: c, reason: collision with root package name */
        public final String f38234c;

        /* renamed from: d, reason: collision with root package name */
        public final boolean f38235d;

        /* renamed from: e, reason: collision with root package name */
        public final String f38236e;

        /* renamed from: f, reason: collision with root package name */
        public final ArrayList f38237f;

        /* renamed from: i, reason: collision with root package name */
        public final boolean f38238i;

        public a(boolean z10, String str, String str2, boolean z11, String str3, ArrayList arrayList, boolean z12) {
            boolean z13;
            ArrayList arrayList2;
            if (z11 && z12) {
                z13 = false;
            } else {
                z13 = true;
            }
            com.google.android.gms.common.internal.r.a("filterByAuthorizedAccounts and requestVerifiedPhoneNumber must not both be true; the Verified Phone Number feature only works in sign-ups.", z13);
            this.f38232a = z10;
            if (z10 && str == null) {
                throw new NullPointerException("serverClientId must be provided if Google ID tokens are requested");
            }
            this.f38233b = str;
            this.f38234c = str2;
            this.f38235d = z11;
            if (arrayList != null && !arrayList.isEmpty()) {
                arrayList2 = new ArrayList(arrayList);
                Collections.sort(arrayList2);
            } else {
                arrayList2 = null;
            }
            this.f38237f = arrayList2;
            this.f38236e = str3;
            this.f38238i = z12;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f38232a != aVar.f38232a || !com.google.android.gms.common.internal.p.a(this.f38233b, aVar.f38233b) || !com.google.android.gms.common.internal.p.a(this.f38234c, aVar.f38234c) || this.f38235d != aVar.f38235d || !com.google.android.gms.common.internal.p.a(this.f38236e, aVar.f38236e) || !com.google.android.gms.common.internal.p.a(this.f38237f, aVar.f38237f) || this.f38238i != aVar.f38238i) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f38232a), this.f38233b, this.f38234c, Boolean.valueOf(this.f38235d), this.f38236e, this.f38237f, Boolean.valueOf(this.f38238i)});
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NonNull Parcel parcel, int i10) {
            int r10 = gb.b.r(20293, parcel);
            gb.b.a(parcel, 1, this.f38232a);
            gb.b.m(parcel, 2, this.f38233b, false);
            gb.b.m(parcel, 3, this.f38234c, false);
            gb.b.a(parcel, 4, this.f38235d);
            gb.b.m(parcel, 5, this.f38236e, false);
            gb.b.o(parcel, 6, this.f38237f);
            gb.b.a(parcel, 7, this.f38238i);
            gb.b.s(r10, parcel);
        }
    }

    /* compiled from: com.google.android.gms:play-services-auth@@20.7.0 */
    /* renamed from: za.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0546b extends gb.a {

        @NonNull
        public static final Parcelable.Creator<C0546b> CREATOR = new v();

        /* renamed from: a, reason: collision with root package name */
        public final boolean f38239a;

        /* renamed from: b, reason: collision with root package name */
        public final String f38240b;

        public C0546b(String str, boolean z10) {
            if (z10) {
                com.google.android.gms.common.internal.r.j(str);
            }
            this.f38239a = z10;
            this.f38240b = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0546b)) {
                return false;
            }
            C0546b c0546b = (C0546b) obj;
            if (this.f38239a == c0546b.f38239a && com.google.android.gms.common.internal.p.a(this.f38240b, c0546b.f38240b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f38239a), this.f38240b});
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NonNull Parcel parcel, int i10) {
            int r10 = gb.b.r(20293, parcel);
            gb.b.a(parcel, 1, this.f38239a);
            gb.b.m(parcel, 2, this.f38240b, false);
            gb.b.s(r10, parcel);
        }
    }

    /* compiled from: com.google.android.gms:play-services-auth@@20.7.0 */
    @Deprecated
    /* loaded from: classes.dex */
    public static final class c extends gb.a {

        @NonNull
        public static final Parcelable.Creator<c> CREATOR = new w();

        /* renamed from: a, reason: collision with root package name */
        public final boolean f38241a;

        /* renamed from: b, reason: collision with root package name */
        public final byte[] f38242b;

        /* renamed from: c, reason: collision with root package name */
        public final String f38243c;

        public c(boolean z10, byte[] bArr, String str) {
            if (z10) {
                com.google.android.gms.common.internal.r.j(bArr);
                com.google.android.gms.common.internal.r.j(str);
            }
            this.f38241a = z10;
            this.f38242b = bArr;
            this.f38243c = str;
        }

        public final boolean equals(Object obj) {
            String str;
            String str2;
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (this.f38241a == cVar.f38241a && Arrays.equals(this.f38242b, cVar.f38242b) && ((str = this.f38243c) == (str2 = cVar.f38243c) || (str != null && str.equals(str2)))) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Arrays.hashCode(this.f38242b) + (Arrays.hashCode(new Object[]{Boolean.valueOf(this.f38241a), this.f38243c}) * 31);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NonNull Parcel parcel, int i10) {
            int r10 = gb.b.r(20293, parcel);
            gb.b.a(parcel, 1, this.f38241a);
            gb.b.d(parcel, 2, this.f38242b, false);
            gb.b.m(parcel, 3, this.f38243c, false);
            gb.b.s(r10, parcel);
        }
    }

    /* compiled from: com.google.android.gms:play-services-auth@@20.7.0 */
    /* loaded from: classes.dex */
    public static final class d extends gb.a {

        @NonNull
        public static final Parcelable.Creator<d> CREATOR = new x();

        /* renamed from: a, reason: collision with root package name */
        public final boolean f38244a;

        public d(boolean z10) {
            this.f38244a = z10;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof d) || this.f38244a != ((d) obj).f38244a) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f38244a)});
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NonNull Parcel parcel, int i10) {
            int r10 = gb.b.r(20293, parcel);
            gb.b.a(parcel, 1, this.f38244a);
            gb.b.s(r10, parcel);
        }
    }

    public b(d dVar, a aVar, String str, boolean z10, int i10, c cVar, C0546b c0546b) {
        com.google.android.gms.common.internal.r.j(dVar);
        this.f38225a = dVar;
        com.google.android.gms.common.internal.r.j(aVar);
        this.f38226b = aVar;
        this.f38227c = str;
        this.f38228d = z10;
        this.f38229e = i10;
        this.f38230f = cVar == null ? new c(false, null, null) : cVar;
        this.f38231i = c0546b == null ? new C0546b(null, false) : c0546b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (!com.google.android.gms.common.internal.p.a(this.f38225a, bVar.f38225a) || !com.google.android.gms.common.internal.p.a(this.f38226b, bVar.f38226b) || !com.google.android.gms.common.internal.p.a(this.f38230f, bVar.f38230f) || !com.google.android.gms.common.internal.p.a(this.f38231i, bVar.f38231i) || !com.google.android.gms.common.internal.p.a(this.f38227c, bVar.f38227c) || this.f38228d != bVar.f38228d || this.f38229e != bVar.f38229e) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f38225a, this.f38226b, this.f38230f, this.f38231i, this.f38227c, Boolean.valueOf(this.f38228d)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.l(parcel, 1, this.f38225a, i10, false);
        gb.b.l(parcel, 2, this.f38226b, i10, false);
        gb.b.m(parcel, 3, this.f38227c, false);
        gb.b.a(parcel, 4, this.f38228d);
        gb.b.g(parcel, 5, this.f38229e);
        gb.b.l(parcel, 6, this.f38230f, i10, false);
        gb.b.l(parcel, 7, this.f38231i, i10, false);
        gb.b.s(r10, parcel);
    }
}
