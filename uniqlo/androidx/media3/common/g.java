package androidx.media3.common;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;

/* compiled from: DrmInitData.java */
/* loaded from: classes.dex */
public final class g implements Comparator<b>, Parcelable {
    public static final Parcelable.Creator<g> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    public final b[] f3928a;

    /* renamed from: b, reason: collision with root package name */
    public int f3929b;

    /* renamed from: c, reason: collision with root package name */
    public final String f3930c;

    /* renamed from: d, reason: collision with root package name */
    public final int f3931d;

    /* compiled from: DrmInitData.java */
    /* loaded from: classes.dex */
    public class a implements Parcelable.Creator<g> {
        @Override // android.os.Parcelable.Creator
        public final g createFromParcel(Parcel parcel) {
            return new g(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final g[] newArray(int i10) {
            return new g[i10];
        }
    }

    public g() {
        throw null;
    }

    public g(String str, ArrayList arrayList) {
        this(str, false, (b[]) arrayList.toArray(new b[0]));
    }

    public final g a(String str) {
        if (d2.y.a(this.f3930c, str)) {
            return this;
        }
        return new g(str, false, this.f3928a);
    }

    @Override // java.util.Comparator
    public final int compare(b bVar, b bVar2) {
        b bVar3 = bVar;
        b bVar4 = bVar2;
        UUID uuid = a2.g.f147a;
        if (uuid.equals(bVar3.f3933b)) {
            if (uuid.equals(bVar4.f3933b)) {
                return 0;
            }
            return 1;
        }
        return bVar3.f3933b.compareTo(bVar4.f3933b);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g.class != obj.getClass()) {
            return false;
        }
        g gVar = (g) obj;
        if (d2.y.a(this.f3930c, gVar.f3930c) && Arrays.equals(this.f3928a, gVar.f3928a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        if (this.f3929b == 0) {
            String str = this.f3930c;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            this.f3929b = (hashCode * 31) + Arrays.hashCode(this.f3928a);
        }
        return this.f3929b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f3930c);
        parcel.writeTypedArray(this.f3928a, 0);
    }

    public g(b... bVarArr) {
        this(null, true, bVarArr);
    }

    public g(String str, boolean z10, b... bVarArr) {
        this.f3930c = str;
        bVarArr = z10 ? (b[]) bVarArr.clone() : bVarArr;
        this.f3928a = bVarArr;
        this.f3931d = bVarArr.length;
        Arrays.sort(bVarArr, this);
    }

    /* compiled from: DrmInitData.java */
    /* loaded from: classes.dex */
    public static final class b implements Parcelable {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        public int f3932a;

        /* renamed from: b, reason: collision with root package name */
        public final UUID f3933b;

        /* renamed from: c, reason: collision with root package name */
        public final String f3934c;

        /* renamed from: d, reason: collision with root package name */
        public final String f3935d;

        /* renamed from: e, reason: collision with root package name */
        public final byte[] f3936e;

        /* compiled from: DrmInitData.java */
        /* loaded from: classes.dex */
        public class a implements Parcelable.Creator<b> {
            @Override // android.os.Parcelable.Creator
            public final b createFromParcel(Parcel parcel) {
                return new b(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final b[] newArray(int i10) {
                return new b[i10];
            }
        }

        public b() {
            throw null;
        }

        public b(UUID uuid, String str, String str2, byte[] bArr) {
            uuid.getClass();
            this.f3933b = uuid;
            this.f3934c = str;
            str2.getClass();
            this.f3935d = str2;
            this.f3936e = bArr;
        }

        public final boolean a(UUID uuid) {
            UUID uuid2 = a2.g.f147a;
            UUID uuid3 = this.f3933b;
            if (!uuid2.equals(uuid3) && !uuid.equals(uuid3)) {
                return false;
            }
            return true;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            b bVar = (b) obj;
            if (!d2.y.a(this.f3934c, bVar.f3934c) || !d2.y.a(this.f3935d, bVar.f3935d) || !d2.y.a(this.f3933b, bVar.f3933b) || !Arrays.equals(this.f3936e, bVar.f3936e)) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            int hashCode;
            if (this.f3932a == 0) {
                int hashCode2 = this.f3933b.hashCode() * 31;
                String str = this.f3934c;
                if (str == null) {
                    hashCode = 0;
                } else {
                    hashCode = str.hashCode();
                }
                this.f3932a = Arrays.hashCode(this.f3936e) + a0.a.d(this.f3935d, (hashCode2 + hashCode) * 31, 31);
            }
            return this.f3932a;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            UUID uuid = this.f3933b;
            parcel.writeLong(uuid.getMostSignificantBits());
            parcel.writeLong(uuid.getLeastSignificantBits());
            parcel.writeString(this.f3934c);
            parcel.writeString(this.f3935d);
            parcel.writeByteArray(this.f3936e);
        }

        public b(Parcel parcel) {
            this.f3933b = new UUID(parcel.readLong(), parcel.readLong());
            this.f3934c = parcel.readString();
            String readString = parcel.readString();
            int i10 = d2.y.f11361a;
            this.f3935d = readString;
            this.f3936e = parcel.createByteArray();
        }
    }

    public g(Parcel parcel) {
        this.f3930c = parcel.readString();
        b[] bVarArr = (b[]) parcel.createTypedArray(b.CREATOR);
        int i10 = d2.y.f11361a;
        this.f3928a = bVarArr;
        this.f3931d = bVarArr.length;
    }
}
