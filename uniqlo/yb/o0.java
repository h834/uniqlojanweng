package yb;

import android.os.Bundle;
import android.os.Parcel;
import com.google.android.gms.internal.measurement.zzbw;
import com.google.android.gms.internal.measurement.zzbx;
import com.google.android.gms.internal.measurement.zznr;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public abstract class o0 extends zzbx implements m0 {
    public o0() {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0002. Please report as an issue. */
    @Override // com.google.android.gms.internal.measurement.zzbx
    public final boolean zza(int i10, Parcel parcel, Parcel parcel2, int i11) {
        ArrayList arrayList = null;
        switch (i10) {
            case 1:
                z zVar = (z) zzbw.zza(parcel, z.CREATOR);
                u5 u5Var = (u5) zzbw.zza(parcel, u5.CREATOR);
                zzbw.zzb(parcel);
                ((h2) this).R(zVar, u5Var);
                parcel2.writeNoException();
                return true;
            case 2:
                z5 z5Var = (z5) zzbw.zza(parcel, z5.CREATOR);
                u5 u5Var2 = (u5) zzbw.zza(parcel, u5.CREATOR);
                zzbw.zzb(parcel);
                ((h2) this).p(z5Var, u5Var2);
                parcel2.writeNoException();
                return true;
            case 3:
            case 8:
            case 22:
            case 23:
            default:
                return false;
            case 4:
                u5 u5Var3 = (u5) zzbw.zza(parcel, u5.CREATOR);
                zzbw.zzb(parcel);
                ((h2) this).q(u5Var3);
                parcel2.writeNoException();
                return true;
            case 5:
                z zVar2 = (z) zzbw.zza(parcel, z.CREATOR);
                String readString = parcel.readString();
                String readString2 = parcel.readString();
                zzbw.zzb(parcel);
                ((h2) this).H(zVar2, readString, readString2);
                parcel2.writeNoException();
                return true;
            case 6:
                u5 u5Var4 = (u5) zzbw.zza(parcel, u5.CREATOR);
                zzbw.zzb(parcel);
                ((h2) this).P(u5Var4);
                parcel2.writeNoException();
                return true;
            case 7:
                u5 u5Var5 = (u5) zzbw.zza(parcel, u5.CREATOR);
                boolean zzc = zzbw.zzc(parcel);
                zzbw.zzb(parcel);
                h2 h2Var = (h2) this;
                h2Var.a0(u5Var5);
                String str = u5Var5.f37339a;
                com.google.android.gms.common.internal.r.j(str);
                s5 s5Var = h2Var.f36980a;
                try {
                    List<b6> list = (List) s5Var.zzl().n(new w2(h2Var, str)).get();
                    ArrayList arrayList2 = new ArrayList(list.size());
                    for (b6 b6Var : list) {
                        if (zzc || !e6.o0(b6Var.f36854c)) {
                            arrayList2.add(new z5(b6Var));
                        }
                    }
                    arrayList = arrayList2;
                } catch (InterruptedException | ExecutionException e10) {
                    w0 zzj = s5Var.zzj();
                    zzj.f37404i.c("Failed to get user properties. appId", w0.o(str), e10);
                }
                parcel2.writeNoException();
                parcel2.writeTypedList(arrayList);
                return true;
            case 9:
                z zVar3 = (z) zzbw.zza(parcel, z.CREATOR);
                String readString3 = parcel.readString();
                zzbw.zzb(parcel);
                byte[] C = ((h2) this).C(zVar3, readString3);
                parcel2.writeNoException();
                parcel2.writeByteArray(C);
                return true;
            case 10:
                long readLong = parcel.readLong();
                String readString4 = parcel.readString();
                String readString5 = parcel.readString();
                String readString6 = parcel.readString();
                zzbw.zzb(parcel);
                ((h2) this).t(readLong, readString4, readString5, readString6);
                parcel2.writeNoException();
                return true;
            case 11:
                u5 u5Var6 = (u5) zzbw.zza(parcel, u5.CREATOR);
                zzbw.zzb(parcel);
                String h = ((h2) this).h(u5Var6);
                parcel2.writeNoException();
                parcel2.writeString(h);
                return true;
            case 12:
                d dVar = (d) zzbw.zza(parcel, d.CREATOR);
                u5 u5Var7 = (u5) zzbw.zza(parcel, u5.CREATOR);
                zzbw.zzb(parcel);
                ((h2) this).o(dVar, u5Var7);
                parcel2.writeNoException();
                return true;
            case 13:
                d dVar2 = (d) zzbw.zza(parcel, d.CREATOR);
                zzbw.zzb(parcel);
                h2 h2Var2 = (h2) this;
                com.google.android.gms.common.internal.r.j(dVar2);
                com.google.android.gms.common.internal.r.j(dVar2.f36871c);
                com.google.android.gms.common.internal.r.f(dVar2.f36869a);
                h2Var2.c(dVar2.f36869a, true);
                h2Var2.Z(new sa.q(3, h2Var2, new d(dVar2)));
                parcel2.writeNoException();
                return true;
            case 14:
                String readString7 = parcel.readString();
                String readString8 = parcel.readString();
                boolean zzc2 = zzbw.zzc(parcel);
                u5 u5Var8 = (u5) zzbw.zza(parcel, u5.CREATOR);
                zzbw.zzb(parcel);
                List<z5> f10 = ((h2) this).f(readString7, readString8, zzc2, u5Var8);
                parcel2.writeNoException();
                parcel2.writeTypedList(f10);
                return true;
            case 15:
                String readString9 = parcel.readString();
                String readString10 = parcel.readString();
                String readString11 = parcel.readString();
                boolean zzc3 = zzbw.zzc(parcel);
                zzbw.zzb(parcel);
                List<z5> l10 = ((h2) this).l(readString9, readString10, readString11, zzc3);
                parcel2.writeNoException();
                parcel2.writeTypedList(l10);
                return true;
            case 16:
                String readString12 = parcel.readString();
                String readString13 = parcel.readString();
                u5 u5Var9 = (u5) zzbw.zza(parcel, u5.CREATOR);
                zzbw.zzb(parcel);
                List<d> x10 = ((h2) this).x(readString12, readString13, u5Var9);
                parcel2.writeNoException();
                parcel2.writeTypedList(x10);
                return true;
            case 17:
                String readString14 = parcel.readString();
                String readString15 = parcel.readString();
                String readString16 = parcel.readString();
                zzbw.zzb(parcel);
                List<d> u = ((h2) this).u(readString14, readString15, readString16);
                parcel2.writeNoException();
                parcel2.writeTypedList(u);
                return true;
            case 18:
                u5 u5Var10 = (u5) zzbw.zza(parcel, u5.CREATOR);
                zzbw.zzb(parcel);
                ((h2) this).y(u5Var10);
                parcel2.writeNoException();
                return true;
            case 19:
                Bundle bundle = (Bundle) zzbw.zza(parcel, Bundle.CREATOR);
                u5 u5Var11 = (u5) zzbw.zza(parcel, u5.CREATOR);
                zzbw.zzb(parcel);
                ((h2) this).mo8d(bundle, u5Var11);
                parcel2.writeNoException();
                return true;
            case 20:
                u5 u5Var12 = (u5) zzbw.zza(parcel, u5.CREATOR);
                zzbw.zzb(parcel);
                ((h2) this).E(u5Var12);
                parcel2.writeNoException();
                return true;
            case 21:
                u5 u5Var13 = (u5) zzbw.zza(parcel, u5.CREATOR);
                zzbw.zzb(parcel);
                h V = ((h2) this).V(u5Var13);
                parcel2.writeNoException();
                zzbw.zzb(parcel2, V);
                return true;
            case 24:
                u5 u5Var14 = (u5) zzbw.zza(parcel, u5.CREATOR);
                Bundle bundle2 = (Bundle) zzbw.zza(parcel, Bundle.CREATOR);
                zzbw.zzb(parcel);
                List d5 = ((h2) this).d(bundle2, u5Var14);
                parcel2.writeNoException();
                parcel2.writeTypedList(d5);
                return true;
            case 25:
                u5 u5Var15 = (u5) zzbw.zza(parcel, u5.CREATOR);
                zzbw.zzb(parcel);
                ((h2) this).Q(u5Var15);
                parcel2.writeNoException();
                return true;
            case 26:
                u5 u5Var16 = (u5) zzbw.zza(parcel, u5.CREATOR);
                zzbw.zzb(parcel);
                ((h2) this).K(u5Var16);
                parcel2.writeNoException();
                return true;
            case 27:
                u5 u5Var17 = (u5) zzbw.zza(parcel, u5.CREATOR);
                zzbw.zzb(parcel);
                ((h2) this).n(u5Var17);
                parcel2.writeNoException();
                return true;
            case 28:
                Bundle bundle3 = (Bundle) zzbw.zza(parcel, Bundle.CREATOR);
                u5 u5Var18 = (u5) zzbw.zza(parcel, u5.CREATOR);
                zzbw.zzb(parcel);
                h2 h2Var3 = (h2) this;
                if (zznr.zza() && h2Var3.f36980a.M().v(null, b0.f36794f1)) {
                    h2Var3.a0(u5Var18);
                    String str2 = u5Var18.f37339a;
                    com.google.android.gms.common.internal.r.j(str2);
                    h2Var3.Z(new com.google.android.gms.common.api.internal.u1(h2Var3, bundle3, str2));
                }
                parcel2.writeNoException();
                return true;
        }
    }
}
