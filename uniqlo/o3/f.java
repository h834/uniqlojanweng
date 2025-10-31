package o3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: SpliceScheduleCommand.java */
/* loaded from: classes.dex */
public final class f extends o3.b {
    public static final Parcelable.Creator<f> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    public final List<c> f25567a;

    /* compiled from: SpliceScheduleCommand.java */
    /* loaded from: classes.dex */
    public class a implements Parcelable.Creator<f> {
        @Override // android.os.Parcelable.Creator
        public final f createFromParcel(Parcel parcel) {
            return new f(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final f[] newArray(int i10) {
            return new f[i10];
        }
    }

    /* compiled from: SpliceScheduleCommand.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final int f25568a;

        /* renamed from: b, reason: collision with root package name */
        public final long f25569b;

        public b(int i10, long j10) {
            this.f25568a = i10;
            this.f25569b = j10;
        }
    }

    public f(ArrayList arrayList) {
        this.f25567a = Collections.unmodifiableList(arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        List<c> list = this.f25567a;
        int size = list.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            c cVar = list.get(i11);
            parcel.writeLong(cVar.f25570a);
            parcel.writeByte(cVar.f25571b ? (byte) 1 : (byte) 0);
            parcel.writeByte(cVar.f25572c ? (byte) 1 : (byte) 0);
            parcel.writeByte(cVar.f25573d ? (byte) 1 : (byte) 0);
            List<b> list2 = cVar.f25575f;
            int size2 = list2.size();
            parcel.writeInt(size2);
            for (int i12 = 0; i12 < size2; i12++) {
                b bVar = list2.get(i12);
                parcel.writeInt(bVar.f25568a);
                parcel.writeLong(bVar.f25569b);
            }
            parcel.writeLong(cVar.f25574e);
            parcel.writeByte(cVar.f25576g ? (byte) 1 : (byte) 0);
            parcel.writeLong(cVar.h);
            parcel.writeInt(cVar.f25577i);
            parcel.writeInt(cVar.f25578j);
            parcel.writeInt(cVar.f25579k);
        }
    }

    public f(Parcel parcel) {
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i10 = 0; i10 < readInt; i10++) {
            arrayList.add(new c(parcel));
        }
        this.f25567a = Collections.unmodifiableList(arrayList);
    }

    /* compiled from: SpliceScheduleCommand.java */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public final long f25570a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f25571b;

        /* renamed from: c, reason: collision with root package name */
        public final boolean f25572c;

        /* renamed from: d, reason: collision with root package name */
        public final boolean f25573d;

        /* renamed from: e, reason: collision with root package name */
        public final long f25574e;

        /* renamed from: f, reason: collision with root package name */
        public final List<b> f25575f;

        /* renamed from: g, reason: collision with root package name */
        public final boolean f25576g;
        public final long h;

        /* renamed from: i, reason: collision with root package name */
        public final int f25577i;

        /* renamed from: j, reason: collision with root package name */
        public final int f25578j;

        /* renamed from: k, reason: collision with root package name */
        public final int f25579k;

        public c(long j10, boolean z10, boolean z11, boolean z12, ArrayList arrayList, long j11, boolean z13, long j12, int i10, int i11, int i12) {
            this.f25570a = j10;
            this.f25571b = z10;
            this.f25572c = z11;
            this.f25573d = z12;
            this.f25575f = Collections.unmodifiableList(arrayList);
            this.f25574e = j11;
            this.f25576g = z13;
            this.h = j12;
            this.f25577i = i10;
            this.f25578j = i11;
            this.f25579k = i12;
        }

        public c(Parcel parcel) {
            this.f25570a = parcel.readLong();
            this.f25571b = parcel.readByte() == 1;
            this.f25572c = parcel.readByte() == 1;
            this.f25573d = parcel.readByte() == 1;
            int readInt = parcel.readInt();
            ArrayList arrayList = new ArrayList(readInt);
            for (int i10 = 0; i10 < readInt; i10++) {
                arrayList.add(new b(parcel.readInt(), parcel.readLong()));
            }
            this.f25575f = Collections.unmodifiableList(arrayList);
            this.f25574e = parcel.readLong();
            this.f25576g = parcel.readByte() == 1;
            this.h = parcel.readLong();
            this.f25577i = parcel.readInt();
            this.f25578j = parcel.readInt();
            this.f25579k = parcel.readInt();
        }
    }
}
