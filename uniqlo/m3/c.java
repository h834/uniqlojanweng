package m3;

import android.os.Parcel;
import android.os.Parcelable;
import d2.y;
import java.util.Arrays;

/* compiled from: ChapterFrame.java */
/* loaded from: classes.dex */
public final class c extends h {
    public static final Parcelable.Creator<c> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    public final String f23066b;

    /* renamed from: c, reason: collision with root package name */
    public final int f23067c;

    /* renamed from: d, reason: collision with root package name */
    public final int f23068d;

    /* renamed from: e, reason: collision with root package name */
    public final long f23069e;

    /* renamed from: f, reason: collision with root package name */
    public final long f23070f;

    /* renamed from: i, reason: collision with root package name */
    public final h[] f23071i;

    /* compiled from: ChapterFrame.java */
    /* loaded from: classes.dex */
    public class a implements Parcelable.Creator<c> {
        @Override // android.os.Parcelable.Creator
        public final c createFromParcel(Parcel parcel) {
            return new c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final c[] newArray(int i10) {
            return new c[i10];
        }
    }

    public c(String str, int i10, int i11, long j10, long j11, h[] hVarArr) {
        super("CHAP");
        this.f23066b = str;
        this.f23067c = i10;
        this.f23068d = i11;
        this.f23069e = j10;
        this.f23070f = j11;
        this.f23071i = hVarArr;
    }

    @Override // m3.h, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f23067c == cVar.f23067c && this.f23068d == cVar.f23068d && this.f23069e == cVar.f23069e && this.f23070f == cVar.f23070f && y.a(this.f23066b, cVar.f23066b) && Arrays.equals(this.f23071i, cVar.f23071i)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int i11 = (((((((527 + this.f23067c) * 31) + this.f23068d) * 31) + ((int) this.f23069e)) * 31) + ((int) this.f23070f)) * 31;
        String str = this.f23066b;
        if (str != null) {
            i10 = str.hashCode();
        } else {
            i10 = 0;
        }
        return i11 + i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f23066b);
        parcel.writeInt(this.f23067c);
        parcel.writeInt(this.f23068d);
        parcel.writeLong(this.f23069e);
        parcel.writeLong(this.f23070f);
        h[] hVarArr = this.f23071i;
        parcel.writeInt(hVarArr.length);
        for (h hVar : hVarArr) {
            parcel.writeParcelable(hVar, 0);
        }
    }

    public c(Parcel parcel) {
        super("CHAP");
        String readString = parcel.readString();
        int i10 = y.f11361a;
        this.f23066b = readString;
        this.f23067c = parcel.readInt();
        this.f23068d = parcel.readInt();
        this.f23069e = parcel.readLong();
        this.f23070f = parcel.readLong();
        int readInt = parcel.readInt();
        this.f23071i = new h[readInt];
        for (int i11 = 0; i11 < readInt; i11++) {
            this.f23071i[i11] = (h) parcel.readParcelable(h.class.getClassLoader());
        }
    }
}
