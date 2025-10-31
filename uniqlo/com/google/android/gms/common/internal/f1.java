package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class f1 implements Parcelable.Creator {
    public static void a(g gVar, Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.g(parcel, 1, gVar.f8710a);
        gb.b.g(parcel, 2, gVar.f8711b);
        gb.b.g(parcel, 3, gVar.f8712c);
        gb.b.m(parcel, 4, gVar.f8713d, false);
        gb.b.f(parcel, 5, gVar.f8714e);
        gb.b.p(parcel, 6, gVar.f8715f, i10);
        gb.b.c(parcel, 7, gVar.f8716i, false);
        gb.b.l(parcel, 8, gVar.f8717p, i10, false);
        gb.b.p(parcel, 10, gVar.f8718q, i10);
        gb.b.p(parcel, 11, gVar.f8719r, i10);
        gb.b.a(parcel, 12, gVar.f8720s);
        gb.b.g(parcel, 13, gVar.f8721t);
        gb.b.a(parcel, 14, gVar.u);
        gb.b.m(parcel, 15, gVar.f8722v, false);
        gb.b.s(r10, parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int x10 = SafeParcelReader.x(parcel);
        Scope[] scopeArr = g.f8708w;
        Bundle bundle = new Bundle();
        fb.d[] dVarArr = g.f8709x;
        fb.d[] dVarArr2 = dVarArr;
        String str = null;
        IBinder iBinder = null;
        Account account = null;
        String str2 = null;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        boolean z10 = false;
        int i13 = 0;
        boolean z11 = false;
        while (parcel.dataPosition() < x10) {
            int readInt = parcel.readInt();
            switch ((char) readInt) {
                case 1:
                    i10 = SafeParcelReader.r(readInt, parcel);
                    break;
                case 2:
                    i11 = SafeParcelReader.r(readInt, parcel);
                    break;
                case 3:
                    i12 = SafeParcelReader.r(readInt, parcel);
                    break;
                case 4:
                    str = SafeParcelReader.f(readInt, parcel);
                    break;
                case 5:
                    iBinder = SafeParcelReader.q(readInt, parcel);
                    break;
                case 6:
                    scopeArr = (Scope[]) SafeParcelReader.i(parcel, readInt, Scope.CREATOR);
                    break;
                case 7:
                    bundle = SafeParcelReader.b(readInt, parcel);
                    break;
                case '\b':
                    account = (Account) SafeParcelReader.e(parcel, readInt, Account.CREATOR);
                    break;
                case '\t':
                default:
                    SafeParcelReader.w(readInt, parcel);
                    break;
                case '\n':
                    dVarArr = (fb.d[]) SafeParcelReader.i(parcel, readInt, fb.d.CREATOR);
                    break;
                case 11:
                    dVarArr2 = (fb.d[]) SafeParcelReader.i(parcel, readInt, fb.d.CREATOR);
                    break;
                case '\f':
                    z10 = SafeParcelReader.l(readInt, parcel);
                    break;
                case '\r':
                    i13 = SafeParcelReader.r(readInt, parcel);
                    break;
                case 14:
                    z11 = SafeParcelReader.l(readInt, parcel);
                    break;
                case 15:
                    str2 = SafeParcelReader.f(readInt, parcel);
                    break;
            }
        }
        SafeParcelReader.k(x10, parcel);
        return new g(i10, i11, i12, str, iBinder, scopeArr, bundle, account, dVarArr, dVarArr2, z10, i13, z11, str2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new g[i10];
    }
}
