package jb;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import kb.a;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class a extends gb.a implements a.b<String, Integer> {

    @NonNull
    public static final Parcelable.Creator<a> CREATOR = new e();

    /* renamed from: a, reason: collision with root package name */
    public final int f17889a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f17890b;

    /* renamed from: c, reason: collision with root package name */
    public final SparseArray f17891c;

    public a() {
        this.f17889a = 1;
        this.f17890b = new HashMap();
        this.f17891c = new SparseArray();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.g(parcel, 1, this.f17889a);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = this.f17890b;
        for (String str : hashMap.keySet()) {
            arrayList.add(new d(str, ((Integer) hashMap.get(str)).intValue()));
        }
        gb.b.q(parcel, 2, arrayList, false);
        gb.b.s(r10, parcel);
    }

    public a(int i10, ArrayList arrayList) {
        this.f17889a = i10;
        this.f17890b = new HashMap();
        this.f17891c = new SparseArray();
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            d dVar = (d) arrayList.get(i11);
            String str = dVar.f17895b;
            int i12 = dVar.f17896c;
            this.f17890b.put(str, Integer.valueOf(i12));
            this.f17891c.put(i12, str);
        }
    }
}
