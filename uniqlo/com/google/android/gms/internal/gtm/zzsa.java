package com.google.android.gms.internal.gtm;

import a0.a;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: com.google.android.gms:play-services-tagmanager-v4-impl@@17.0.1 */
/* loaded from: classes.dex */
public final class zzsa {
    /* JADX WARN: Multi-variable type inference failed */
    public static zzak zza(zzak zzakVar) {
        zzal zzg = zzak.zzg();
        zzg.zzt(1);
        zzg.zzt(zzakVar.zzO());
        zzg.zzi();
        zzg.zza(zzakVar.zzq());
        zzg.zzo(zzakVar.zzN());
        return (zzak) zzg.zzC();
    }

    public static zzrs zzb(zzaa zzaaVar) {
        zzak[] zzakVarArr = new zzak[zzaaVar.zzf()];
        for (int i10 = 0; i10 < zzaaVar.zzf(); i10++) {
            zze(i10, zzaaVar, zzakVarArr, new HashSet(0));
        }
        zzru zzruVar = new zzru(null);
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < zzaaVar.zze(); i11++) {
            arrayList.add(zzf(zzaaVar.zzi(i11), zzaaVar, zzakVarArr, i11));
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i12 = 0; i12 < zzaaVar.zzc(); i12++) {
            arrayList2.add(zzf(zzaaVar.zzh(i12), zzaaVar, zzakVarArr, i12));
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i13 = 0; i13 < zzaaVar.zza(); i13++) {
            zzro zzf = zzf(zzaaVar.zzg(i13), zzaaVar, zzakVarArr, i13);
            zzruVar.zzb(zzf);
            arrayList3.add(zzf);
        }
        for (zzac zzacVar : zzaaVar.zzr()) {
            zzry zzryVar = new zzry(null);
            Iterator<Integer> it = zzacVar.zzh().iterator();
            while (it.hasNext()) {
                zzryVar.zzg((zzro) arrayList2.get(it.next().intValue()));
            }
            Iterator<Integer> it2 = zzacVar.zzg().iterator();
            while (it2.hasNext()) {
                zzryVar.zzf((zzro) arrayList2.get(it2.next().intValue()));
            }
            Iterator<Integer> it3 = zzacVar.zze().iterator();
            while (it3.hasNext()) {
                zzryVar.zzd((zzro) arrayList.get(it3.next().intValue()));
            }
            Iterator<Integer> it4 = zzacVar.zzf().iterator();
            while (it4.hasNext()) {
                zzryVar.zze(zzaaVar.zzn(it4.next().intValue()).zzp());
            }
            Iterator<Integer> it5 = zzacVar.zzk().iterator();
            while (it5.hasNext()) {
                zzryVar.zzj((zzro) arrayList.get(it5.next().intValue()));
            }
            Iterator<Integer> it6 = zzacVar.zzl().iterator();
            while (it6.hasNext()) {
                zzryVar.zzk(zzaaVar.zzn(it6.next().intValue()).zzp());
            }
            Iterator<Integer> it7 = zzacVar.zzc().iterator();
            while (it7.hasNext()) {
                zzryVar.zzb((zzro) arrayList3.get(it7.next().intValue()));
            }
            Iterator<Integer> it8 = zzacVar.zzd().iterator();
            while (it8.hasNext()) {
                zzryVar.zzc(zzaaVar.zzn(it8.next().intValue()).zzp());
            }
            Iterator<Integer> it9 = zzacVar.zzi().iterator();
            while (it9.hasNext()) {
                zzryVar.zzh((zzro) arrayList3.get(it9.next().intValue()));
            }
            Iterator<Integer> it10 = zzacVar.zzj().iterator();
            while (it10.hasNext()) {
                zzryVar.zzi(zzaaVar.zzn(it10.next().intValue()).zzp());
            }
            zzruVar.zzc(zzryVar.zza());
        }
        zzruVar.zze(zzaaVar.zzo());
        zzruVar.zzd(zzaaVar.zzd());
        return zzruVar.zza();
    }

    public static void zzc(InputStream inputStream, OutputStream outputStream) {
        byte[] bArr = new byte[1024];
        while (true) {
            int read = inputStream.read(bArr);
            if (read == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, read);
            }
        }
    }

    private static zzae zzd(zzak zzakVar) {
        zzux<zzak, zzae> zzuxVar = zzae.zza;
        if (!zzakVar.zzW(zzuxVar)) {
            String valueOf = String.valueOf(zzakVar);
            zzh(a.n(new StringBuilder(valueOf.length() + 54), "Expected a ServingValue and didn't get one. Value is: ", valueOf));
        }
        return (zzae) zzakVar.zzV(zzuxVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static zzak zze(int i10, zzaa zzaaVar, zzak[] zzakVarArr, Set<Integer> set) {
        zzal zzalVar;
        Integer valueOf = Integer.valueOf(i10);
        if (set.contains(valueOf)) {
            String valueOf2 = String.valueOf(set);
            StringBuilder sb2 = new StringBuilder(valueOf2.length() + 90);
            sb2.append("Value cycle detected.  Current value reference: ");
            sb2.append(i10);
            sb2.append(".  Previous value references: ");
            sb2.append(valueOf2);
            sb2.append(".");
            zzh(sb2.toString());
        }
        zzal zzalVar2 = (zzal) ((zzak) zzg(zzaaVar.zzs(), i10, "values")).zzZ();
        zzak zzakVar = zzakVarArr[i10];
        if (zzakVar != null) {
            return zzakVar;
        }
        set.add(valueOf);
        int zzu = zzalVar2.zzu();
        if (zzu != 2) {
            if (zzu != 3) {
                if (zzu != 4) {
                    if (zzu == 7) {
                        zzalVar = (zzal) zza((zzak) zzalVar2.zzC()).zzZ();
                        zzae zzd = zzd((zzak) zzalVar2.zzC());
                        zzalVar.zzm();
                        Iterator<Integer> it = zzd.zzi().iterator();
                        while (it.hasNext()) {
                            zzalVar.zzh(zze(it.next().intValue(), zzaaVar, zzakVarArr, set));
                        }
                    }
                } else {
                    zzalVar = (zzal) zza((zzak) zzalVar2.zzC()).zzZ();
                    zzalVar.zzr(com.google.android.gms.tagmanager.zzfv.zzn(com.google.android.gms.tagmanager.zzfv.zzl(zze(zzd((zzak) zzalVar2.zzC()).zza(), zzaaVar, zzakVarArr, set))));
                }
            } else {
                zzalVar = (zzal) zza((zzak) zzalVar2.zzC()).zzZ();
                zzae zzd2 = zzd((zzak) zzalVar2.zzC());
                if (zzd2.zzc() != zzd2.zzd()) {
                    int zzc = zzd2.zzc();
                    int zzd3 = zzd2.zzd();
                    StringBuilder sb3 = new StringBuilder(58);
                    sb3.append("Uneven map keys (");
                    sb3.append(zzc);
                    sb3.append(") and map values (");
                    sb3.append(zzd3);
                    sb3.append(")");
                    zzh(sb3.toString());
                }
                zzalVar.zzk();
                zzalVar.zzl();
                Iterator<Integer> it2 = zzd2.zzg().iterator();
                while (it2.hasNext()) {
                    zzalVar.zzf(zze(it2.next().intValue(), zzaaVar, zzakVarArr, set));
                }
                Iterator<Integer> it3 = zzd2.zzh().iterator();
                while (it3.hasNext()) {
                    zzalVar.zzg(zze(it3.next().intValue(), zzaaVar, zzakVarArr, set));
                }
            }
            zzalVar2 = zzalVar;
        } else {
            zzae zzd4 = zzd((zzak) zzalVar2.zzC());
            zzalVar2 = (zzal) zza((zzak) zzalVar2.zzC()).zzZ();
            zzalVar2.zzj();
            Iterator<Integer> it4 = zzd4.zzf().iterator();
            while (it4.hasNext()) {
                zzalVar2.zze(zze(it4.next().intValue(), zzaaVar, zzakVarArr, set));
            }
        }
        zzakVarArr[i10] = (zzak) zzalVar2.zzC();
        set.remove(Integer.valueOf(i10));
        return (zzak) zzalVar2.zzC();
    }

    private static zzro zzf(zzs zzsVar, zzaa zzaaVar, zzak[] zzakVarArr, int i10) {
        zzrq zzrqVar = new zzrq(null);
        Iterator<Integer> it = zzsVar.zzc().iterator();
        while (it.hasNext()) {
            zzy zzyVar = (zzy) zzg(zzaaVar.zzq(), it.next().intValue(), "properties");
            String str = (String) zzg(zzaaVar.zzp(), zzyVar.zza(), "keys");
            int zzc = zzyVar.zzc();
            if (zzc < 0 || zzc >= zzakVarArr.length) {
                StringBuilder sb2 = new StringBuilder(51);
                sb2.append("Index out of bounds detected: ");
                sb2.append(zzc);
                sb2.append(" in values");
                zzh(sb2.toString());
            }
            zzak zzakVar = zzakVarArr[zzc];
            if (zzb.PUSH_AFTER_EVALUATE.toString().equals(str)) {
                zzrqVar.zzc(zzakVar);
            } else {
                zzrqVar.zzb(str, zzakVar);
            }
        }
        return zzrqVar.zza();
    }

    private static <T> T zzg(List<T> list, int i10, String str) {
        if (i10 < 0 || i10 >= list.size()) {
            StringBuilder sb2 = new StringBuilder(str.length() + 45);
            sb2.append("Index out of bounds detected: ");
            sb2.append(i10);
            sb2.append(" in ");
            sb2.append(str);
            zzh(sb2.toString());
        }
        return list.get(i10);
    }

    private static void zzh(String str) {
        com.google.android.gms.tagmanager.zzdh.zza(str);
        throw new zzrz(str);
    }
}
