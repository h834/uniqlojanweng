package m3;

import android.os.Parcel;
import android.os.Parcelable;
import d2.y;

/* compiled from: InternalFrame.java */
/* loaded from: classes.dex */
public final class i extends h {
    public static final Parcelable.Creator<i> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    public final String f23090b;

    /* renamed from: c, reason: collision with root package name */
    public final String f23091c;

    /* renamed from: d, reason: collision with root package name */
    public final String f23092d;

    /* compiled from: InternalFrame.java */
    /* loaded from: classes.dex */
    public class a implements Parcelable.Creator<i> {
        @Override // android.os.Parcelable.Creator
        public final i createFromParcel(Parcel parcel) {
            return new i(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final i[] newArray(int i10) {
            return new i[i10];
        }
    }

    public i(String str, String str2, String str3) {
        super("----");
        this.f23090b = str;
        this.f23091c = str2;
        this.f23092d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        if (y.a(this.f23091c, iVar.f23091c) && y.a(this.f23090b, iVar.f23090b) && y.a(this.f23092d, iVar.f23092d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int i11;
        int i12 = 0;
        String str = this.f23090b;
        if (str != null) {
            i10 = str.hashCode();
        } else {
            i10 = 0;
        }
        int i13 = (527 + i10) * 31;
        String str2 = this.f23091c;
        if (str2 != null) {
            i11 = str2.hashCode();
        } else {
            i11 = 0;
        }
        int i14 = (i13 + i11) * 31;
        String str3 = this.f23092d;
        if (str3 != null) {
            i12 = str3.hashCode();
        }
        return i14 + i12;
    }

    @Override // m3.h
    public final String toString() {
        return this.f23089a + ": domain=" + this.f23090b + ", description=" + this.f23091c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f23089a);
        parcel.writeString(this.f23090b);
        parcel.writeString(this.f23092d);
    }

    public i(Parcel parcel) {
        super("----");
        String readString = parcel.readString();
        int i10 = y.f11361a;
        this.f23090b = readString;
        this.f23091c = parcel.readString();
        this.f23092d = parcel.readString();
    }
}
