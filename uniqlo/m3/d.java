package m3;

import android.os.Parcel;
import android.os.Parcelable;
import d2.y;
import java.util.Arrays;

/* compiled from: ChapterTocFrame.java */
/* loaded from: classes.dex */
public final class d extends h {
    public static final Parcelable.Creator<d> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    public final String f23072b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f23073c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f23074d;

    /* renamed from: e, reason: collision with root package name */
    public final String[] f23075e;

    /* renamed from: f, reason: collision with root package name */
    public final h[] f23076f;

    /* compiled from: ChapterTocFrame.java */
    /* loaded from: classes.dex */
    public class a implements Parcelable.Creator<d> {
        @Override // android.os.Parcelable.Creator
        public final d createFromParcel(Parcel parcel) {
            return new d(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final d[] newArray(int i10) {
            return new d[i10];
        }
    }

    public d(String str, boolean z10, boolean z11, String[] strArr, h[] hVarArr) {
        super("CTOC");
        this.f23072b = str;
        this.f23073c = z10;
        this.f23074d = z11;
        this.f23075e = strArr;
        this.f23076f = hVarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f23073c == dVar.f23073c && this.f23074d == dVar.f23074d && y.a(this.f23072b, dVar.f23072b) && Arrays.equals(this.f23075e, dVar.f23075e) && Arrays.equals(this.f23076f, dVar.f23076f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int i11 = (((527 + (this.f23073c ? 1 : 0)) * 31) + (this.f23074d ? 1 : 0)) * 31;
        String str = this.f23072b;
        if (str != null) {
            i10 = str.hashCode();
        } else {
            i10 = 0;
        }
        return i11 + i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f23072b);
        parcel.writeByte(this.f23073c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f23074d ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.f23075e);
        h[] hVarArr = this.f23076f;
        parcel.writeInt(hVarArr.length);
        for (h hVar : hVarArr) {
            parcel.writeParcelable(hVar, 0);
        }
    }

    public d(Parcel parcel) {
        super("CTOC");
        String readString = parcel.readString();
        int i10 = y.f11361a;
        this.f23072b = readString;
        this.f23073c = parcel.readByte() != 0;
        this.f23074d = parcel.readByte() != 0;
        this.f23075e = parcel.createStringArray();
        int readInt = parcel.readInt();
        this.f23076f = new h[readInt];
        for (int i11 = 0; i11 < readInt; i11++) {
            this.f23076f[i11] = (h) parcel.readParcelable(h.class.getClassLoader());
        }
    }
}
