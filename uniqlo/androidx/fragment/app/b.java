package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.fragment.app.s0;
import java.util.ArrayList;

/* compiled from: BackStackRecordState.java */
/* loaded from: classes.dex */
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    public final int[] f3347a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList<String> f3348b;

    /* renamed from: c, reason: collision with root package name */
    public final int[] f3349c;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f3350d;

    /* renamed from: e, reason: collision with root package name */
    public final int f3351e;

    /* renamed from: f, reason: collision with root package name */
    public final String f3352f;

    /* renamed from: i, reason: collision with root package name */
    public final int f3353i;

    /* renamed from: p, reason: collision with root package name */
    public final int f3354p;

    /* renamed from: q, reason: collision with root package name */
    public final CharSequence f3355q;

    /* renamed from: r, reason: collision with root package name */
    public final int f3356r;

    /* renamed from: s, reason: collision with root package name */
    public final CharSequence f3357s;

    /* renamed from: t, reason: collision with root package name */
    public final ArrayList<String> f3358t;
    public final ArrayList<String> u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f3359v;

    /* compiled from: BackStackRecordState.java */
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

    public b(androidx.fragment.app.a aVar) {
        int size = aVar.f3555a.size();
        this.f3347a = new int[size * 6];
        if (aVar.f3561g) {
            this.f3348b = new ArrayList<>(size);
            this.f3349c = new int[size];
            this.f3350d = new int[size];
            int i10 = 0;
            int i11 = 0;
            while (i10 < size) {
                s0.a aVar2 = aVar.f3555a.get(i10);
                int i12 = i11 + 1;
                this.f3347a[i11] = aVar2.f3570a;
                ArrayList<String> arrayList = this.f3348b;
                Fragment fragment = aVar2.f3571b;
                arrayList.add(fragment != null ? fragment.f3301f : null);
                int[] iArr = this.f3347a;
                int i13 = i12 + 1;
                iArr[i12] = aVar2.f3572c ? 1 : 0;
                int i14 = i13 + 1;
                iArr[i13] = aVar2.f3573d;
                int i15 = i14 + 1;
                iArr[i14] = aVar2.f3574e;
                int i16 = i15 + 1;
                iArr[i15] = aVar2.f3575f;
                iArr[i16] = aVar2.f3576g;
                this.f3349c[i10] = aVar2.h.ordinal();
                this.f3350d[i10] = aVar2.f3577i.ordinal();
                i10++;
                i11 = i16 + 1;
            }
            this.f3351e = aVar.f3560f;
            this.f3352f = aVar.f3562i;
            this.f3353i = aVar.f3337s;
            this.f3354p = aVar.f3563j;
            this.f3355q = aVar.f3564k;
            this.f3356r = aVar.f3565l;
            this.f3357s = aVar.f3566m;
            this.f3358t = aVar.f3567n;
            this.u = aVar.f3568o;
            this.f3359v = aVar.f3569p;
            return;
        }
        throw new IllegalStateException("Not on back stack");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeIntArray(this.f3347a);
        parcel.writeStringList(this.f3348b);
        parcel.writeIntArray(this.f3349c);
        parcel.writeIntArray(this.f3350d);
        parcel.writeInt(this.f3351e);
        parcel.writeString(this.f3352f);
        parcel.writeInt(this.f3353i);
        parcel.writeInt(this.f3354p);
        TextUtils.writeToParcel(this.f3355q, parcel, 0);
        parcel.writeInt(this.f3356r);
        TextUtils.writeToParcel(this.f3357s, parcel, 0);
        parcel.writeStringList(this.f3358t);
        parcel.writeStringList(this.u);
        parcel.writeInt(this.f3359v ? 1 : 0);
    }

    public b(Parcel parcel) {
        this.f3347a = parcel.createIntArray();
        this.f3348b = parcel.createStringArrayList();
        this.f3349c = parcel.createIntArray();
        this.f3350d = parcel.createIntArray();
        this.f3351e = parcel.readInt();
        this.f3352f = parcel.readString();
        this.f3353i = parcel.readInt();
        this.f3354p = parcel.readInt();
        this.f3355q = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f3356r = parcel.readInt();
        this.f3357s = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f3358t = parcel.createStringArrayList();
        this.u = parcel.createStringArrayList();
        this.f3359v = parcel.readInt() != 0;
    }
}
