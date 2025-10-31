package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.fido.fido2.api.common.AttestationConveyancePreference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import pe.m;
import tb.d0;
import tb.n;
import tb.o;

/* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* loaded from: classes.dex */
public final class d extends m {

    @NonNull
    public static final Parcelable.Creator<d> CREATOR = new d0();

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final n f8840a;

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final o f8841b;

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final byte[] f8842c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final List f8843d;

    /* renamed from: e, reason: collision with root package name */
    public final Double f8844e;

    /* renamed from: f, reason: collision with root package name */
    public final List f8845f;

    /* renamed from: i, reason: collision with root package name */
    public final c f8846i;

    /* renamed from: p, reason: collision with root package name */
    public final Integer f8847p;

    /* renamed from: q, reason: collision with root package name */
    public final TokenBinding f8848q;

    /* renamed from: r, reason: collision with root package name */
    public final AttestationConveyancePreference f8849r;

    /* renamed from: s, reason: collision with root package name */
    public final tb.a f8850s;

    public d(@NonNull n nVar, @NonNull o oVar, @NonNull byte[] bArr, @NonNull ArrayList arrayList, Double d5, ArrayList arrayList2, c cVar, Integer num, TokenBinding tokenBinding, String str, tb.a aVar) {
        r.j(nVar);
        this.f8840a = nVar;
        r.j(oVar);
        this.f8841b = oVar;
        r.j(bArr);
        this.f8842c = bArr;
        r.j(arrayList);
        this.f8843d = arrayList;
        this.f8844e = d5;
        this.f8845f = arrayList2;
        this.f8846i = cVar;
        this.f8847p = num;
        this.f8848q = tokenBinding;
        if (str != null) {
            try {
                this.f8849r = AttestationConveyancePreference.fromString(str);
            } catch (AttestationConveyancePreference.UnsupportedAttestationConveyancePreferenceException e10) {
                throw new IllegalArgumentException(e10);
            }
        } else {
            this.f8849r = null;
        }
        this.f8850s = aVar;
    }

    public final boolean equals(@NonNull Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (p.a(this.f8840a, dVar.f8840a) && p.a(this.f8841b, dVar.f8841b) && Arrays.equals(this.f8842c, dVar.f8842c) && p.a(this.f8844e, dVar.f8844e)) {
            List list = this.f8843d;
            List list2 = dVar.f8843d;
            if (list.containsAll(list2) && list2.containsAll(list)) {
                List list3 = this.f8845f;
                List list4 = dVar.f8845f;
                if (((list3 == null && list4 == null) || (list3 != null && list4 != null && list3.containsAll(list4) && list4.containsAll(list3))) && p.a(this.f8846i, dVar.f8846i) && p.a(this.f8847p, dVar.f8847p) && p.a(this.f8848q, dVar.f8848q) && p.a(this.f8849r, dVar.f8849r) && p.a(this.f8850s, dVar.f8850s)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8840a, this.f8841b, Integer.valueOf(Arrays.hashCode(this.f8842c)), this.f8843d, this.f8844e, this.f8845f, this.f8846i, this.f8847p, this.f8848q, this.f8849r, this.f8850s});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        String attestationConveyancePreference;
        int r10 = gb.b.r(20293, parcel);
        gb.b.l(parcel, 2, this.f8840a, i10, false);
        gb.b.l(parcel, 3, this.f8841b, i10, false);
        gb.b.d(parcel, 4, this.f8842c, false);
        gb.b.q(parcel, 5, this.f8843d, false);
        gb.b.e(parcel, 6, this.f8844e);
        gb.b.q(parcel, 7, this.f8845f, false);
        gb.b.l(parcel, 8, this.f8846i, i10, false);
        gb.b.i(parcel, 9, this.f8847p);
        gb.b.l(parcel, 10, this.f8848q, i10, false);
        AttestationConveyancePreference attestationConveyancePreference2 = this.f8849r;
        if (attestationConveyancePreference2 == null) {
            attestationConveyancePreference = null;
        } else {
            attestationConveyancePreference = attestationConveyancePreference2.toString();
        }
        gb.b.m(parcel, 11, attestationConveyancePreference, false);
        gb.b.l(parcel, 12, this.f8850s, i10, false);
        gb.b.s(r10, parcel);
    }
}
