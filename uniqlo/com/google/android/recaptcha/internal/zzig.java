package com.google.android.recaptcha.internal;

import a0.f;
import androidx.activity.b;
import com.google.android.recaptcha.internal.zzif;
import com.google.android.recaptcha.internal.zzig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public abstract class zzig<MessageType extends zzig<MessageType, BuilderType>, BuilderType extends zzif<MessageType, BuilderType>> implements zzlx {
    protected int zza = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static void zzc(Iterable iterable, List list) {
        byte[] bArr = zzla.zzb;
        iterable.getClass();
        if (iterable instanceof zzlj) {
            List zza = ((zzlj) iterable).zza();
            zzlj zzljVar = (zzlj) list;
            int size = list.size();
            for (Object obj : zza) {
                if (obj == null) {
                    String c10 = b.c("Element at index ", zzljVar.size() - size, " is null.");
                    int size2 = zzljVar.size();
                    while (true) {
                        size2--;
                        if (size2 < size) {
                            break;
                        } else {
                            zzljVar.remove(size2);
                        }
                    }
                    throw new NullPointerException(c10);
                }
                if (obj instanceof zziv) {
                    zzljVar.zzb();
                } else if (obj instanceof byte[]) {
                    byte[] bArr2 = (byte[]) obj;
                    zziv.zzk(bArr2, 0, bArr2.length);
                    zzljVar.zzb();
                } else {
                    zzljVar.add((String) obj);
                }
            }
            return;
        }
        if (!(iterable instanceof zzmf)) {
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(iterable.size() + list.size());
            }
            int size3 = list.size();
            for (Object obj2 : iterable) {
                if (obj2 == null) {
                    String c11 = b.c("Element at index ", list.size() - size3, " is null.");
                    int size4 = list.size();
                    while (true) {
                        size4--;
                        if (size4 < size3) {
                            break;
                        } else {
                            list.remove(size4);
                        }
                    }
                    throw new NullPointerException(c11);
                }
                list.add(obj2);
            }
            return;
        }
        list.addAll(iterable);
    }

    public int zza(zzmk zzmkVar) {
        throw null;
    }

    @Override // com.google.android.recaptcha.internal.zzlx
    public final zziv zzb() {
        try {
            int zzn = zzn();
            zziv zzivVar = zziv.zzb;
            byte[] bArr = new byte[zzn];
            zzjg zzz = zzjg.zzz(bArr, 0, zzn);
            zze(zzz);
            zzz.zzA();
            return new zziu(bArr);
        } catch (IOException e10) {
            throw new RuntimeException(f.i("Serializing ", getClass().getName(), " to a ByteString threw an IOException (should never happen)."), e10);
        }
    }

    public final byte[] zzd() {
        try {
            int zzn = zzn();
            byte[] bArr = new byte[zzn];
            zzjg zzz = zzjg.zzz(bArr, 0, zzn);
            zze(zzz);
            zzz.zzA();
            return bArr;
        } catch (IOException e10) {
            throw new RuntimeException(f.i("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e10);
        }
    }
}
