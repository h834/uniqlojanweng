package com.google.android.gms.fido.u2f.api.common;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import ub.e;

/* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
@Deprecated
/* loaded from: classes.dex */
public class RegisterRequestParams extends RequestParams {

    @NonNull
    public static final Parcelable.Creator<RegisterRequestParams> CREATOR = new e();

    /* renamed from: a, reason: collision with root package name */
    public final Integer f8856a;

    /* renamed from: b, reason: collision with root package name */
    public final Double f8857b;

    /* renamed from: c, reason: collision with root package name */
    public final Uri f8858c;

    /* renamed from: d, reason: collision with root package name */
    public final List f8859d;

    /* renamed from: e, reason: collision with root package name */
    public final List f8860e;

    /* renamed from: f, reason: collision with root package name */
    public final ChannelIdValue f8861f;

    /* renamed from: i, reason: collision with root package name */
    public final String f8862i;

    public RegisterRequestParams(Integer num, Double d5, Uri uri, ArrayList arrayList, ArrayList arrayList2, ChannelIdValue channelIdValue, String str) {
        boolean z10;
        boolean z11;
        boolean z12;
        this.f8856a = num;
        this.f8857b = d5;
        this.f8858c = uri;
        if (arrayList != null && !arrayList.isEmpty()) {
            z10 = true;
        } else {
            z10 = false;
        }
        r.a("empty list of register requests is provided", z10);
        this.f8859d = arrayList;
        this.f8860e = arrayList2;
        this.f8861f = channelIdValue;
        HashSet hashSet = new HashSet();
        if (uri != null) {
            hashSet.add(uri);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (uri == null && bVar.f8877d == null) {
                z12 = false;
            } else {
                z12 = true;
            }
            r.a("register request has null appId and no request appId is provided", z12);
            String str2 = bVar.f8877d;
            if (str2 != null) {
                hashSet.add(Uri.parse(str2));
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ub.a aVar = (ub.a) it2.next();
            if (uri == null && aVar.f32485b == null) {
                z11 = false;
            } else {
                z11 = true;
            }
            r.a("registered key has null appId and no request appId is provided", z11);
            String str3 = aVar.f32485b;
            if (str3 != null) {
                hashSet.add(Uri.parse(str3));
            }
        }
        r.a("Display Hint cannot be longer than 80 characters", str == null || str.length() <= 80);
        this.f8862i = str;
    }

    public final boolean equals(@NonNull Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RegisterRequestParams)) {
            return false;
        }
        RegisterRequestParams registerRequestParams = (RegisterRequestParams) obj;
        if (p.a(this.f8856a, registerRequestParams.f8856a) && p.a(this.f8857b, registerRequestParams.f8857b) && p.a(this.f8858c, registerRequestParams.f8858c) && p.a(this.f8859d, registerRequestParams.f8859d)) {
            List list = this.f8860e;
            List list2 = registerRequestParams.f8860e;
            if (((list == null && list2 == null) || (list != null && list2 != null && list.containsAll(list2) && list2.containsAll(list))) && p.a(this.f8861f, registerRequestParams.f8861f) && p.a(this.f8862i, registerRequestParams.f8862i)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8856a, this.f8858c, this.f8857b, this.f8859d, this.f8860e, this.f8861f, this.f8862i});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.i(parcel, 2, this.f8856a);
        gb.b.e(parcel, 3, this.f8857b);
        gb.b.l(parcel, 4, this.f8858c, i10, false);
        gb.b.q(parcel, 5, this.f8859d, false);
        gb.b.q(parcel, 6, this.f8860e, false);
        gb.b.l(parcel, 7, this.f8861f, i10, false);
        gb.b.m(parcel, 8, this.f8862i, false);
        gb.b.s(r10, parcel);
    }
}
