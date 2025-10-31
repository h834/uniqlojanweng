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
import ub.g;

/* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
@Deprecated
/* loaded from: classes.dex */
public class SignRequestParams extends RequestParams {

    @NonNull
    public static final Parcelable.Creator<SignRequestParams> CREATOR = new g();

    /* renamed from: a, reason: collision with root package name */
    public final Integer f8863a;

    /* renamed from: b, reason: collision with root package name */
    public final Double f8864b;

    /* renamed from: c, reason: collision with root package name */
    public final Uri f8865c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f8866d;

    /* renamed from: e, reason: collision with root package name */
    public final List f8867e;

    /* renamed from: f, reason: collision with root package name */
    public final ChannelIdValue f8868f;

    /* renamed from: i, reason: collision with root package name */
    public final String f8869i;

    public SignRequestParams(Integer num, Double d5, Uri uri, byte[] bArr, ArrayList arrayList, ChannelIdValue channelIdValue, String str) {
        boolean z10;
        boolean z11;
        this.f8863a = num;
        this.f8864b = d5;
        this.f8865c = uri;
        this.f8866d = bArr;
        if (arrayList != null && !arrayList.isEmpty()) {
            z10 = true;
        } else {
            z10 = false;
        }
        r.a("registeredKeys must not be null or empty", z10);
        this.f8867e = arrayList;
        this.f8868f = channelIdValue;
        HashSet hashSet = new HashSet();
        if (uri != null) {
            hashSet.add(uri);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ub.a aVar = (ub.a) it.next();
            if (aVar.f32485b == null && uri == null) {
                z11 = false;
            } else {
                z11 = true;
            }
            r.a("registered key has null appId and no request appId is provided", z11);
            String str2 = aVar.f32485b;
            if (str2 != null) {
                hashSet.add(Uri.parse(str2));
            }
        }
        r.a("Display Hint cannot be longer than 80 characters", str == null || str.length() <= 80);
        this.f8869i = str;
    }

    public final boolean equals(@NonNull Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SignRequestParams)) {
            return false;
        }
        SignRequestParams signRequestParams = (SignRequestParams) obj;
        if (p.a(this.f8863a, signRequestParams.f8863a) && p.a(this.f8864b, signRequestParams.f8864b) && p.a(this.f8865c, signRequestParams.f8865c) && Arrays.equals(this.f8866d, signRequestParams.f8866d)) {
            List list = this.f8867e;
            List list2 = signRequestParams.f8867e;
            if (list.containsAll(list2) && list2.containsAll(list) && p.a(this.f8868f, signRequestParams.f8868f) && p.a(this.f8869i, signRequestParams.f8869i)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8863a, this.f8865c, this.f8864b, this.f8867e, this.f8868f, this.f8869i, Integer.valueOf(Arrays.hashCode(this.f8866d))});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.i(parcel, 2, this.f8863a);
        gb.b.e(parcel, 3, this.f8864b);
        gb.b.l(parcel, 4, this.f8865c, i10, false);
        gb.b.d(parcel, 5, this.f8866d, false);
        gb.b.q(parcel, 6, this.f8867e, false);
        gb.b.l(parcel, 7, this.f8868f, i10, false);
        gb.b.m(parcel, 8, this.f8869i, false);
        gb.b.s(r10, parcel);
    }
}
