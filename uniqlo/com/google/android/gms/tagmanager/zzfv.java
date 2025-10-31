package com.google.android.gms.tagmanager;

import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.gtm.zzak;
import com.google.android.gms.internal.gtm.zzal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: com.google.android.gms:play-services-tagmanager-v4-impl@@17.0.1 */
@VisibleForTesting
/* loaded from: classes.dex */
public final class zzfv {
    private static final Long zza = new Long(0);
    private static final Double zzb = new Double(0.0d);
    private static final zzfu zzc = zzfu.zzd(0);
    private static final String zzd;
    private static final Boolean zze;
    private static final List<Object> zzf;
    private static final Map<Object, Object> zzg;
    private static final zzak zzh;

    static {
        String str = new String("");
        zzd = str;
        zze = new Boolean(false);
        zzf = new ArrayList(0);
        zzg = new HashMap();
        zzh = zzc(str);
    }

    public static zzak zzc(Object obj) {
        String cls;
        String str;
        zzal zzg2 = zzak.zzg();
        zzg2.zzt(1);
        if (obj instanceof zzak) {
            return (zzak) obj;
        }
        boolean z10 = false;
        if (obj instanceof String) {
            zzg2.zzt(1);
            zzg2.zzs((String) obj);
        } else if (obj instanceof List) {
            zzg2.zzt(2);
            List list = (List) obj;
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            boolean z11 = false;
            while (it.hasNext()) {
                zzak zzc2 = zzc(it.next());
                zzak zzakVar = zzh;
                if (zzc2 == zzakVar) {
                    return zzakVar;
                }
                if (!z11 && !zzc2.zzN()) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                arrayList.add(zzc2);
            }
            zzg2.zzj();
            zzg2.zzb(arrayList);
            z10 = z11;
        } else if (obj instanceof Map) {
            zzg2.zzt(3);
            Set<Map.Entry> entrySet = ((Map) obj).entrySet();
            ArrayList arrayList2 = new ArrayList(entrySet.size());
            ArrayList arrayList3 = new ArrayList(entrySet.size());
            boolean z12 = false;
            for (Map.Entry entry : entrySet) {
                zzak zzc3 = zzc(entry.getKey());
                zzak zzc4 = zzc(entry.getValue());
                zzak zzakVar2 = zzh;
                if (zzc3 != zzakVar2 && zzc4 != zzakVar2) {
                    if (!z12 && !zzc3.zzN() && !zzc4.zzN()) {
                        z12 = false;
                    } else {
                        z12 = true;
                    }
                    arrayList2.add(zzc3);
                    arrayList3.add(zzc4);
                } else {
                    return zzakVar2;
                }
            }
            zzg2.zzk();
            zzg2.zzc(arrayList2);
            zzg2.zzl();
            zzg2.zzd(arrayList3);
            z10 = z12;
        } else if (zzr(obj)) {
            zzg2.zzt(1);
            zzg2.zzs(obj.toString());
        } else if (zzs(obj)) {
            zzg2.zzt(6);
            zzg2.zzq(zzp(obj));
        } else if (obj instanceof Boolean) {
            zzg2.zzt(8);
            zzg2.zzn(((Boolean) obj).booleanValue());
        } else {
            if (obj == null) {
                cls = "null";
            } else {
                cls = obj.getClass().toString();
            }
            String valueOf = String.valueOf(cls);
            if (valueOf.length() != 0) {
                str = "Converting to Value from unknown object type: ".concat(valueOf);
            } else {
                str = new String("Converting to Value from unknown object type: ");
            }
            zzdh.zza(str);
            return zzh;
        }
        zzg2.zzo(z10);
        return (zzak) zzg2.zzC();
    }

    public static Object zzl(zzak zzakVar) {
        String str;
        if (zzakVar == null) {
            return null;
        }
        switch (zzakVar.zzO()) {
            case 1:
                return zzakVar.zzp();
            case 2:
                ArrayList arrayList = new ArrayList(zzakVar.zza());
                Iterator<zzak> it = zzakVar.zzr().iterator();
                while (it.hasNext()) {
                    Object zzl = zzl(it.next());
                    if (zzl == null) {
                        return null;
                    }
                    arrayList.add(zzl);
                }
                return arrayList;
            case 3:
                if (zzakVar.zzc() != zzakVar.zzd()) {
                    String valueOf = String.valueOf(zzakVar.toString());
                    if (valueOf.length() != 0) {
                        str = "Converting an invalid value to object: ".concat(valueOf);
                    } else {
                        str = new String("Converting an invalid value to object: ");
                    }
                    zzdh.zza(str);
                    return null;
                }
                HashMap hashMap = new HashMap(zzakVar.zzd());
                for (int i10 = 0; i10 < zzakVar.zzc(); i10++) {
                    Object zzl2 = zzl(zzakVar.zzk(i10));
                    Object zzl3 = zzl(zzakVar.zzl(i10));
                    if (zzl2 == null || zzl3 == null) {
                        return null;
                    }
                    hashMap.put(zzl2, zzl3);
                }
                return hashMap;
            case 4:
                zzdh.zza("Trying to convert a macro reference to object");
                return null;
            case 5:
                zzdh.zza("Trying to convert a function id to object");
                return null;
            case 6:
                return Long.valueOf(zzakVar.zzf());
            case 7:
                StringBuilder sb2 = new StringBuilder();
                Iterator<zzak> it2 = zzakVar.zzs().iterator();
                while (it2.hasNext()) {
                    String zzn = zzn(zzl(it2.next()));
                    if (zzn == zzd) {
                        return null;
                    }
                    sb2.append(zzn);
                }
                return sb2.toString();
            default:
                return Boolean.valueOf(zzakVar.zzM());
        }
    }

    public static String zzn(Object obj) {
        if (obj == null) {
            return zzd;
        }
        return obj.toString();
    }

    private static long zzp(Object obj) {
        if (obj instanceof Number) {
            return ((Number) obj).longValue();
        }
        zzdh.zza("getInt64 received non-Number");
        return 0L;
    }

    private static boolean zzr(Object obj) {
        if ((obj instanceof Double) || (obj instanceof Float)) {
            return true;
        }
        if ((obj instanceof zzfu) && ((zzfu) obj).zzf()) {
            return true;
        }
        return false;
    }

    private static boolean zzs(Object obj) {
        if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
            return true;
        }
        if ((obj instanceof zzfu) && ((zzfu) obj).zzg()) {
            return true;
        }
        return false;
    }
}
