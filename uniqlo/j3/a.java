package j3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.i;
import androidx.media3.common.m;
import d2.y;
import java.util.Arrays;

/* compiled from: EventMessage.java */
/* loaded from: classes.dex */
public final class a implements m.b {
    public static final Parcelable.Creator<a> CREATOR;

    /* renamed from: i, reason: collision with root package name */
    public static final i f17769i;

    /* renamed from: p, reason: collision with root package name */
    public static final i f17770p;

    /* renamed from: a, reason: collision with root package name */
    public final String f17771a;

    /* renamed from: b, reason: collision with root package name */
    public final String f17772b;

    /* renamed from: c, reason: collision with root package name */
    public final long f17773c;

    /* renamed from: d, reason: collision with root package name */
    public final long f17774d;

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f17775e;

    /* renamed from: f, reason: collision with root package name */
    public int f17776f;

    /* compiled from: EventMessage.java */
    /* renamed from: j3.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0252a implements Parcelable.Creator<a> {
        @Override // android.os.Parcelable.Creator
        public final a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final a[] newArray(int i10) {
            return new a[i10];
        }
    }

    static {
        i.a aVar = new i.a();
        aVar.f3988k = "application/id3";
        f17769i = aVar.a();
        i.a aVar2 = new i.a();
        aVar2.f3988k = "application/x-scte35";
        f17770p = aVar2.a();
        CREATOR = new C0252a();
    }

    public a(String str, String str2, long j10, long j11, byte[] bArr) {
        this.f17771a = str;
        this.f17772b = str2;
        this.f17773c = j10;
        this.f17774d = j11;
        this.f17775e = bArr;
    }

    @Override // androidx.media3.common.m.b
    public final byte[] V() {
        if (r() != null) {
            return this.f17775e;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f17773c == aVar.f17773c && this.f17774d == aVar.f17774d && y.a(this.f17771a, aVar.f17771a) && y.a(this.f17772b, aVar.f17772b) && Arrays.equals(this.f17775e, aVar.f17775e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        if (this.f17776f == 0) {
            int i11 = 0;
            String str = this.f17771a;
            if (str != null) {
                i10 = str.hashCode();
            } else {
                i10 = 0;
            }
            int i12 = (527 + i10) * 31;
            String str2 = this.f17772b;
            if (str2 != null) {
                i11 = str2.hashCode();
            }
            int i13 = (i12 + i11) * 31;
            long j10 = this.f17773c;
            int i14 = (i13 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f17774d;
            this.f17776f = Arrays.hashCode(this.f17775e) + ((i14 + ((int) (j11 ^ (j11 >>> 32)))) * 31);
        }
        return this.f17776f;
    }

    @Override // androidx.media3.common.m.b
    public final i r() {
        String str = this.f17771a;
        str.getClass();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1468477611:
                if (str.equals("urn:scte:scte35:2014:bin")) {
                    c10 = 0;
                    break;
                }
                break;
            case -795945609:
                if (str.equals("https://aomedia.org/emsg/ID3")) {
                    c10 = 1;
                    break;
                }
                break;
            case 1303648457:
                if (str.equals("https://developer.apple.com/streaming/emsg-id3")) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return f17770p;
            case 1:
            case 2:
                return f17769i;
            default:
                return null;
        }
    }

    public final String toString() {
        return "EMSG: scheme=" + this.f17771a + ", id=" + this.f17774d + ", durationMs=" + this.f17773c + ", value=" + this.f17772b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f17771a);
        parcel.writeString(this.f17772b);
        parcel.writeLong(this.f17773c);
        parcel.writeLong(this.f17774d);
        parcel.writeByteArray(this.f17775e);
    }

    public a(Parcel parcel) {
        String readString = parcel.readString();
        int i10 = y.f11361a;
        this.f17771a = readString;
        this.f17772b = parcel.readString();
        this.f17773c = parcel.readLong();
        this.f17774d = parcel.readLong();
        this.f17775e = parcel.createByteArray();
    }
}
