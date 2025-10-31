package o3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: SpliceInsertCommand.java */
/* loaded from: classes.dex */
public final class d extends o3.b {
    public static final Parcelable.Creator<d> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    public final long f25552a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f25553b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f25554c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f25555d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f25556e;

    /* renamed from: f, reason: collision with root package name */
    public final long f25557f;

    /* renamed from: i, reason: collision with root package name */
    public final long f25558i;

    /* renamed from: p, reason: collision with root package name */
    public final List<b> f25559p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f25560q;

    /* renamed from: r, reason: collision with root package name */
    public final long f25561r;

    /* renamed from: s, reason: collision with root package name */
    public final int f25562s;

    /* renamed from: t, reason: collision with root package name */
    public final int f25563t;
    public final int u;

    /* compiled from: SpliceInsertCommand.java */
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

    /* compiled from: SpliceInsertCommand.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final int f25564a;

        /* renamed from: b, reason: collision with root package name */
        public final long f25565b;

        /* renamed from: c, reason: collision with root package name */
        public final long f25566c;

        public b(long j10, int i10, long j11) {
            this.f25564a = i10;
            this.f25565b = j10;
            this.f25566c = j11;
        }
    }

    public d(long j10, boolean z10, boolean z11, boolean z12, boolean z13, long j11, long j12, List<b> list, boolean z14, long j13, int i10, int i11, int i12) {
        this.f25552a = j10;
        this.f25553b = z10;
        this.f25554c = z11;
        this.f25555d = z12;
        this.f25556e = z13;
        this.f25557f = j11;
        this.f25558i = j12;
        this.f25559p = Collections.unmodifiableList(list);
        this.f25560q = z14;
        this.f25561r = j13;
        this.f25562s = i10;
        this.f25563t = i11;
        this.u = i12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f25552a);
        parcel.writeByte(this.f25553b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f25554c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f25555d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f25556e ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f25557f);
        parcel.writeLong(this.f25558i);
        List<b> list = this.f25559p;
        int size = list.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = list.get(i11);
            parcel.writeInt(bVar.f25564a);
            parcel.writeLong(bVar.f25565b);
            parcel.writeLong(bVar.f25566c);
        }
        parcel.writeByte(this.f25560q ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f25561r);
        parcel.writeInt(this.f25562s);
        parcel.writeInt(this.f25563t);
        parcel.writeInt(this.u);
    }

    public d(Parcel parcel) {
        this.f25552a = parcel.readLong();
        this.f25553b = parcel.readByte() == 1;
        this.f25554c = parcel.readByte() == 1;
        this.f25555d = parcel.readByte() == 1;
        this.f25556e = parcel.readByte() == 1;
        this.f25557f = parcel.readLong();
        this.f25558i = parcel.readLong();
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i10 = 0; i10 < readInt; i10++) {
            arrayList.add(new b(parcel.readLong(), parcel.readInt(), parcel.readLong()));
        }
        this.f25559p = Collections.unmodifiableList(arrayList);
        this.f25560q = parcel.readByte() == 1;
        this.f25561r = parcel.readLong();
        this.f25562s = parcel.readInt();
        this.f25563t = parcel.readInt();
        this.u = parcel.readInt();
    }
}
