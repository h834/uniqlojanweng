package vb;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
public final class c extends gb.a {

    @NonNull
    public static final Parcelable.Creator<c> CREATOR = new d1();

    /* renamed from: e, reason: collision with root package name */
    @NonNull
    public static final c1 f33267e = new c1();

    /* renamed from: a, reason: collision with root package name */
    public final List f33268a;

    /* renamed from: b, reason: collision with root package name */
    public final String f33269b;

    /* renamed from: c, reason: collision with root package name */
    public final List f33270c;

    /* renamed from: d, reason: collision with root package name */
    public final String f33271d;

    public c(@NonNull ArrayList arrayList, String str, ArrayList arrayList2, String str2) {
        boolean z10;
        List unmodifiableList;
        if (arrayList != null) {
            if (arrayList.size() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            com.google.android.gms.common.internal.r.a("transitions can't be empty.", z10);
            TreeSet treeSet = new TreeSet(f33267e);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                b bVar = (b) it.next();
                com.google.android.gms.common.internal.r.a(String.format("Found duplicated transition: %s.", bVar), treeSet.add(bVar));
            }
            this.f33268a = Collections.unmodifiableList(arrayList);
            this.f33269b = str;
            if (arrayList2 == null) {
                unmodifiableList = Collections.emptyList();
            } else {
                unmodifiableList = Collections.unmodifiableList(arrayList2);
            }
            this.f33270c = unmodifiableList;
            this.f33271d = str2;
            return;
        }
        throw new NullPointerException("transitions can't be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass()) {
            c cVar = (c) obj;
            if (com.google.android.gms.common.internal.p.a(this.f33268a, cVar.f33268a) && com.google.android.gms.common.internal.p.a(this.f33269b, cVar.f33269b) && com.google.android.gms.common.internal.p.a(this.f33271d, cVar.f33271d) && com.google.android.gms.common.internal.p.a(this.f33270c, cVar.f33270c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int i11;
        int hashCode = this.f33268a.hashCode() * 31;
        int i12 = 0;
        String str = this.f33269b;
        if (str != null) {
            i10 = str.hashCode();
        } else {
            i10 = 0;
        }
        int i13 = (hashCode + i10) * 31;
        List list = this.f33270c;
        if (list != null) {
            i11 = list.hashCode();
        } else {
            i11 = 0;
        }
        int i14 = (i13 + i11) * 31;
        String str2 = this.f33271d;
        if (str2 != null) {
            i12 = str2.hashCode();
        }
        return i14 + i12;
    }

    @NonNull
    public final String toString() {
        String valueOf = String.valueOf(this.f33268a);
        String valueOf2 = String.valueOf(this.f33270c);
        int length = valueOf.length();
        String str = this.f33269b;
        int length2 = String.valueOf(str).length();
        int length3 = valueOf2.length();
        String str2 = this.f33271d;
        StringBuilder sb2 = new StringBuilder(length + 79 + length2 + length3 + String.valueOf(str2).length());
        ag.x.m(sb2, "ActivityTransitionRequest [mTransitions=", valueOf, ", mTag='", str);
        ag.x.m(sb2, "', mClients=", valueOf2, ", mAttributionTag=", str2);
        sb2.append(']');
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        com.google.android.gms.common.internal.r.j(parcel);
        int r10 = gb.b.r(20293, parcel);
        gb.b.q(parcel, 1, this.f33268a, false);
        gb.b.m(parcel, 2, this.f33269b, false);
        gb.b.q(parcel, 3, this.f33270c, false);
        gb.b.m(parcel, 4, this.f33271d, false);
        gb.b.s(r10, parcel);
    }
}
