package n2;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.media3.common.m;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: HlsTrackMetadataEntry.java */
/* loaded from: classes.dex */
public final class o implements m.b {
    public static final Parcelable.Creator<o> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    public final String f23947a;

    /* renamed from: b, reason: collision with root package name */
    public final String f23948b;

    /* renamed from: c, reason: collision with root package name */
    public final List<b> f23949c;

    /* compiled from: HlsTrackMetadataEntry.java */
    /* loaded from: classes.dex */
    public class a implements Parcelable.Creator<o> {
        @Override // android.os.Parcelable.Creator
        public final o createFromParcel(Parcel parcel) {
            return new o(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final o[] newArray(int i10) {
            return new o[i10];
        }
    }

    public o(String str, String str2, List<b> list) {
        this.f23947a = str;
        this.f23948b = str2;
        this.f23949c = Collections.unmodifiableList(new ArrayList(list));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o.class != obj.getClass()) {
            return false;
        }
        o oVar = (o) obj;
        if (TextUtils.equals(this.f23947a, oVar.f23947a) && TextUtils.equals(this.f23948b, oVar.f23948b) && this.f23949c.equals(oVar.f23949c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int i11 = 0;
        String str = this.f23947a;
        if (str != null) {
            i10 = str.hashCode();
        } else {
            i10 = 0;
        }
        int i12 = i10 * 31;
        String str2 = this.f23948b;
        if (str2 != null) {
            i11 = str2.hashCode();
        }
        return this.f23949c.hashCode() + ((i12 + i11) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("HlsTrackMetadataEntry");
        String str2 = this.f23947a;
        if (str2 != null) {
            str = a0.a.n(a0.f.o(" [", str2, ", "), this.f23948b, "]");
        } else {
            str = "";
        }
        sb2.append(str);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f23947a);
        parcel.writeString(this.f23948b);
        List<b> list = this.f23949c;
        int size = list.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            parcel.writeParcelable(list.get(i11), 0);
        }
    }

    public o(Parcel parcel) {
        this.f23947a = parcel.readString();
        this.f23948b = parcel.readString();
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i10 = 0; i10 < readInt; i10++) {
            arrayList.add((b) parcel.readParcelable(b.class.getClassLoader()));
        }
        this.f23949c = Collections.unmodifiableList(arrayList);
    }

    /* compiled from: HlsTrackMetadataEntry.java */
    /* loaded from: classes.dex */
    public static final class b implements Parcelable {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        public final int f23950a;

        /* renamed from: b, reason: collision with root package name */
        public final int f23951b;

        /* renamed from: c, reason: collision with root package name */
        public final String f23952c;

        /* renamed from: d, reason: collision with root package name */
        public final String f23953d;

        /* renamed from: e, reason: collision with root package name */
        public final String f23954e;

        /* renamed from: f, reason: collision with root package name */
        public final String f23955f;

        /* compiled from: HlsTrackMetadataEntry.java */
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

        public b(String str, String str2, String str3, int i10, int i11, String str4) {
            this.f23950a = i10;
            this.f23951b = i11;
            this.f23952c = str;
            this.f23953d = str2;
            this.f23954e = str3;
            this.f23955f = str4;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f23950a == bVar.f23950a && this.f23951b == bVar.f23951b && TextUtils.equals(this.f23952c, bVar.f23952c) && TextUtils.equals(this.f23953d, bVar.f23953d) && TextUtils.equals(this.f23954e, bVar.f23954e) && TextUtils.equals(this.f23955f, bVar.f23955f)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i10;
            int i11;
            int i12;
            int i13 = ((this.f23950a * 31) + this.f23951b) * 31;
            int i14 = 0;
            String str = this.f23952c;
            if (str != null) {
                i10 = str.hashCode();
            } else {
                i10 = 0;
            }
            int i15 = (i13 + i10) * 31;
            String str2 = this.f23953d;
            if (str2 != null) {
                i11 = str2.hashCode();
            } else {
                i11 = 0;
            }
            int i16 = (i15 + i11) * 31;
            String str3 = this.f23954e;
            if (str3 != null) {
                i12 = str3.hashCode();
            } else {
                i12 = 0;
            }
            int i17 = (i16 + i12) * 31;
            String str4 = this.f23955f;
            if (str4 != null) {
                i14 = str4.hashCode();
            }
            return i17 + i14;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f23950a);
            parcel.writeInt(this.f23951b);
            parcel.writeString(this.f23952c);
            parcel.writeString(this.f23953d);
            parcel.writeString(this.f23954e);
            parcel.writeString(this.f23955f);
        }

        public b(Parcel parcel) {
            this.f23950a = parcel.readInt();
            this.f23951b = parcel.readInt();
            this.f23952c = parcel.readString();
            this.f23953d = parcel.readString();
            this.f23954e = parcel.readString();
            this.f23955f = parcel.readString();
        }
    }
}
