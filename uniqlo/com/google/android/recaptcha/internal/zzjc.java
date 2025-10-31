package com.google.android.recaptcha.internal;

import com.google.android.gms.common.api.a;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzjc implements zzmj {
    private final zzjb zza;
    private int zzb;
    private int zzc;
    private int zzd = 0;

    private zzjc(zzjb zzjbVar) {
        byte[] bArr = zzla.zzb;
        this.zza = zzjbVar;
        zzjbVar.zzc = this;
    }

    private final void zzP(Object obj, zzmk zzmkVar, zzkd zzkdVar) {
        int i10 = this.zzc;
        this.zzc = ((this.zzb >>> 3) << 3) | 4;
        try {
            zzmkVar.zzh(obj, this, zzkdVar);
            if (this.zzb == this.zzc) {
            } else {
                throw zzlc.zzg();
            }
        } finally {
            this.zzc = i10;
        }
    }

    private final void zzQ(Object obj, zzmk zzmkVar, zzkd zzkdVar) {
        zzjb zzjbVar = this.zza;
        int zzn = zzjbVar.zzn();
        if (zzjbVar.zza < zzjbVar.zzb) {
            int zze = this.zza.zze(zzn);
            this.zza.zza++;
            zzmkVar.zzh(obj, this, zzkdVar);
            this.zza.zzz(0);
            r4.zza--;
            this.zza.zzA(zze);
            return;
        }
        throw new zzlc("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
    }

    private final void zzR(int i10) {
        if (this.zza.zzd() == i10) {
        } else {
            throw zzlc.zzi();
        }
    }

    private final void zzS(int i10) {
        if ((this.zzb & 7) == i10) {
        } else {
            throw zzlc.zza();
        }
    }

    private static final void zzT(int i10) {
        if ((i10 & 3) == 0) {
        } else {
            throw zzlc.zzg();
        }
    }

    private static final void zzU(int i10) {
        if ((i10 & 7) == 0) {
        } else {
            throw zzlc.zzg();
        }
    }

    public static zzjc zzq(zzjb zzjbVar) {
        zzjc zzjcVar = zzjbVar.zzc;
        if (zzjcVar != null) {
            return zzjcVar;
        }
        return new zzjc(zzjbVar);
    }

    @Override // com.google.android.recaptcha.internal.zzmj
    public final void zzA(List list) {
        int zzm;
        int i10;
        if (list instanceof zzlm) {
            zzlm zzlmVar = (zzlm) list;
            int i11 = this.zzb & 7;
            if (i11 != 1) {
                if (i11 == 2) {
                    int zzn = this.zza.zzn();
                    zzU(zzn);
                    int zzd = this.zza.zzd() + zzn;
                    do {
                        zzlmVar.zzg(this.zza.zzo());
                    } while (this.zza.zzd() < zzd);
                    return;
                }
                throw zzlc.zza();
            }
            do {
                zzlmVar.zzg(this.zza.zzo());
                if (!this.zza.zzC()) {
                    i10 = this.zza.zzm();
                } else {
                    return;
                }
            } while (i10 == this.zzb);
        } else {
            int i12 = this.zzb & 7;
            if (i12 != 1) {
                if (i12 == 2) {
                    int zzn2 = this.zza.zzn();
                    zzU(zzn2);
                    int zzd2 = this.zza.zzd() + zzn2;
                    do {
                        list.add(Long.valueOf(this.zza.zzo()));
                    } while (this.zza.zzd() < zzd2);
                    return;
                }
                throw zzlc.zza();
            }
            do {
                list.add(Long.valueOf(this.zza.zzo()));
                if (!this.zza.zzC()) {
                    zzm = this.zza.zzm();
                } else {
                    return;
                }
            } while (zzm == this.zzb);
            i10 = zzm;
        }
        this.zzd = i10;
    }

    @Override // com.google.android.recaptcha.internal.zzmj
    public final void zzB(List list) {
        int zzm;
        int i10;
        if (list instanceof zzkk) {
            zzkk zzkkVar = (zzkk) list;
            int i11 = this.zzb & 7;
            if (i11 != 2) {
                if (i11 != 5) {
                    throw zzlc.zza();
                }
                do {
                    zzkkVar.zzf(this.zza.zzc());
                    if (!this.zza.zzC()) {
                        i10 = this.zza.zzm();
                    } else {
                        return;
                    }
                } while (i10 == this.zzb);
            } else {
                int zzn = this.zza.zzn();
                zzT(zzn);
                int zzd = this.zza.zzd() + zzn;
                do {
                    zzkkVar.zzf(this.zza.zzc());
                } while (this.zza.zzd() < zzd);
                return;
            }
        } else {
            int i12 = this.zzb & 7;
            if (i12 != 2) {
                if (i12 != 5) {
                    throw zzlc.zza();
                }
                do {
                    list.add(Float.valueOf(this.zza.zzc()));
                    if (!this.zza.zzC()) {
                        zzm = this.zza.zzm();
                    } else {
                        return;
                    }
                } while (zzm == this.zzb);
                i10 = zzm;
            } else {
                int zzn2 = this.zza.zzn();
                zzT(zzn2);
                int zzd2 = this.zza.zzd() + zzn2;
                do {
                    list.add(Float.valueOf(this.zza.zzc()));
                } while (this.zza.zzd() < zzd2);
                return;
            }
        }
        this.zzd = i10;
    }

    @Override // com.google.android.recaptcha.internal.zzmj
    @Deprecated
    public final void zzC(List list, zzmk zzmkVar, zzkd zzkdVar) {
        int zzm;
        int i10 = this.zzb;
        if ((i10 & 7) != 3) {
            throw zzlc.zza();
        }
        do {
            Object zze = zzmkVar.zze();
            zzP(zze, zzmkVar, zzkdVar);
            zzmkVar.zzf(zze);
            list.add(zze);
            if (!this.zza.zzC() && this.zzd == 0) {
                zzm = this.zza.zzm();
            } else {
                return;
            }
        } while (zzm == i10);
        this.zzd = zzm;
    }

    @Override // com.google.android.recaptcha.internal.zzmj
    public final void zzD(List list) {
        int zzm;
        int i10;
        if (list instanceof zzkt) {
            zzkt zzktVar = (zzkt) list;
            int i11 = this.zzb & 7;
            if (i11 != 0) {
                if (i11 == 2) {
                    zzjb zzjbVar = this.zza;
                    int zzd = zzjbVar.zzd() + zzjbVar.zzn();
                    do {
                        zzktVar.zzh(this.zza.zzh());
                    } while (this.zza.zzd() < zzd);
                    zzR(zzd);
                    return;
                }
                throw zzlc.zza();
            }
            do {
                zzktVar.zzh(this.zza.zzh());
                if (!this.zza.zzC()) {
                    i10 = this.zza.zzm();
                } else {
                    return;
                }
            } while (i10 == this.zzb);
        } else {
            int i12 = this.zzb & 7;
            if (i12 != 0) {
                if (i12 == 2) {
                    zzjb zzjbVar2 = this.zza;
                    int zzd2 = zzjbVar2.zzd() + zzjbVar2.zzn();
                    do {
                        list.add(Integer.valueOf(this.zza.zzh()));
                    } while (this.zza.zzd() < zzd2);
                    zzR(zzd2);
                    return;
                }
                throw zzlc.zza();
            }
            do {
                list.add(Integer.valueOf(this.zza.zzh()));
                if (!this.zza.zzC()) {
                    zzm = this.zza.zzm();
                } else {
                    return;
                }
            } while (zzm == this.zzb);
            i10 = zzm;
        }
        this.zzd = i10;
    }

    @Override // com.google.android.recaptcha.internal.zzmj
    public final void zzE(List list) {
        int zzm;
        int i10;
        if (list instanceof zzlm) {
            zzlm zzlmVar = (zzlm) list;
            int i11 = this.zzb & 7;
            if (i11 != 0) {
                if (i11 == 2) {
                    zzjb zzjbVar = this.zza;
                    int zzd = zzjbVar.zzd() + zzjbVar.zzn();
                    do {
                        zzlmVar.zzg(this.zza.zzp());
                    } while (this.zza.zzd() < zzd);
                    zzR(zzd);
                    return;
                }
                throw zzlc.zza();
            }
            do {
                zzlmVar.zzg(this.zza.zzp());
                if (!this.zza.zzC()) {
                    i10 = this.zza.zzm();
                } else {
                    return;
                }
            } while (i10 == this.zzb);
        } else {
            int i12 = this.zzb & 7;
            if (i12 != 0) {
                if (i12 == 2) {
                    zzjb zzjbVar2 = this.zza;
                    int zzd2 = zzjbVar2.zzd() + zzjbVar2.zzn();
                    do {
                        list.add(Long.valueOf(this.zza.zzp()));
                    } while (this.zza.zzd() < zzd2);
                    zzR(zzd2);
                    return;
                }
                throw zzlc.zza();
            }
            do {
                list.add(Long.valueOf(this.zza.zzp()));
                if (!this.zza.zzC()) {
                    zzm = this.zza.zzm();
                } else {
                    return;
                }
            } while (zzm == this.zzb);
            i10 = zzm;
        }
        this.zzd = i10;
    }

    @Override // com.google.android.recaptcha.internal.zzmj
    public final void zzF(List list, zzmk zzmkVar, zzkd zzkdVar) {
        int zzm;
        int i10 = this.zzb;
        if ((i10 & 7) != 2) {
            throw zzlc.zza();
        }
        do {
            Object zze = zzmkVar.zze();
            zzQ(zze, zzmkVar, zzkdVar);
            zzmkVar.zzf(zze);
            list.add(zze);
            if (!this.zza.zzC() && this.zzd == 0) {
                zzm = this.zza.zzm();
            } else {
                return;
            }
        } while (zzm == i10);
        this.zzd = zzm;
    }

    @Override // com.google.android.recaptcha.internal.zzmj
    public final void zzG(List list) {
        int zzm;
        int i10;
        if (list instanceof zzkt) {
            zzkt zzktVar = (zzkt) list;
            int i11 = this.zzb & 7;
            if (i11 != 2) {
                if (i11 != 5) {
                    throw zzlc.zza();
                }
                do {
                    zzktVar.zzh(this.zza.zzk());
                    if (!this.zza.zzC()) {
                        i10 = this.zza.zzm();
                    } else {
                        return;
                    }
                } while (i10 == this.zzb);
            } else {
                int zzn = this.zza.zzn();
                zzT(zzn);
                int zzd = this.zza.zzd() + zzn;
                do {
                    zzktVar.zzh(this.zza.zzk());
                } while (this.zza.zzd() < zzd);
                return;
            }
        } else {
            int i12 = this.zzb & 7;
            if (i12 != 2) {
                if (i12 != 5) {
                    throw zzlc.zza();
                }
                do {
                    list.add(Integer.valueOf(this.zza.zzk()));
                    if (!this.zza.zzC()) {
                        zzm = this.zza.zzm();
                    } else {
                        return;
                    }
                } while (zzm == this.zzb);
                i10 = zzm;
            } else {
                int zzn2 = this.zza.zzn();
                zzT(zzn2);
                int zzd2 = this.zza.zzd() + zzn2;
                do {
                    list.add(Integer.valueOf(this.zza.zzk()));
                } while (this.zza.zzd() < zzd2);
                return;
            }
        }
        this.zzd = i10;
    }

    @Override // com.google.android.recaptcha.internal.zzmj
    public final void zzH(List list) {
        int zzm;
        int i10;
        if (list instanceof zzlm) {
            zzlm zzlmVar = (zzlm) list;
            int i11 = this.zzb & 7;
            if (i11 != 1) {
                if (i11 == 2) {
                    int zzn = this.zza.zzn();
                    zzU(zzn);
                    int zzd = this.zza.zzd() + zzn;
                    do {
                        zzlmVar.zzg(this.zza.zzt());
                    } while (this.zza.zzd() < zzd);
                    return;
                }
                throw zzlc.zza();
            }
            do {
                zzlmVar.zzg(this.zza.zzt());
                if (!this.zza.zzC()) {
                    i10 = this.zza.zzm();
                } else {
                    return;
                }
            } while (i10 == this.zzb);
        } else {
            int i12 = this.zzb & 7;
            if (i12 != 1) {
                if (i12 == 2) {
                    int zzn2 = this.zza.zzn();
                    zzU(zzn2);
                    int zzd2 = this.zza.zzd() + zzn2;
                    do {
                        list.add(Long.valueOf(this.zza.zzt()));
                    } while (this.zza.zzd() < zzd2);
                    return;
                }
                throw zzlc.zza();
            }
            do {
                list.add(Long.valueOf(this.zza.zzt()));
                if (!this.zza.zzC()) {
                    zzm = this.zza.zzm();
                } else {
                    return;
                }
            } while (zzm == this.zzb);
            i10 = zzm;
        }
        this.zzd = i10;
    }

    @Override // com.google.android.recaptcha.internal.zzmj
    public final void zzI(List list) {
        int zzm;
        int i10;
        if (list instanceof zzkt) {
            zzkt zzktVar = (zzkt) list;
            int i11 = this.zzb & 7;
            if (i11 != 0) {
                if (i11 == 2) {
                    zzjb zzjbVar = this.zza;
                    int zzd = zzjbVar.zzd() + zzjbVar.zzn();
                    do {
                        zzktVar.zzh(this.zza.zzl());
                    } while (this.zza.zzd() < zzd);
                    zzR(zzd);
                    return;
                }
                throw zzlc.zza();
            }
            do {
                zzktVar.zzh(this.zza.zzl());
                if (!this.zza.zzC()) {
                    i10 = this.zza.zzm();
                } else {
                    return;
                }
            } while (i10 == this.zzb);
        } else {
            int i12 = this.zzb & 7;
            if (i12 != 0) {
                if (i12 == 2) {
                    zzjb zzjbVar2 = this.zza;
                    int zzd2 = zzjbVar2.zzd() + zzjbVar2.zzn();
                    do {
                        list.add(Integer.valueOf(this.zza.zzl()));
                    } while (this.zza.zzd() < zzd2);
                    zzR(zzd2);
                    return;
                }
                throw zzlc.zza();
            }
            do {
                list.add(Integer.valueOf(this.zza.zzl()));
                if (!this.zza.zzC()) {
                    zzm = this.zza.zzm();
                } else {
                    return;
                }
            } while (zzm == this.zzb);
            i10 = zzm;
        }
        this.zzd = i10;
    }

    @Override // com.google.android.recaptcha.internal.zzmj
    public final void zzJ(List list) {
        int zzm;
        int i10;
        if (list instanceof zzlm) {
            zzlm zzlmVar = (zzlm) list;
            int i11 = this.zzb & 7;
            if (i11 != 0) {
                if (i11 == 2) {
                    zzjb zzjbVar = this.zza;
                    int zzd = zzjbVar.zzd() + zzjbVar.zzn();
                    do {
                        zzlmVar.zzg(this.zza.zzu());
                    } while (this.zza.zzd() < zzd);
                    zzR(zzd);
                    return;
                }
                throw zzlc.zza();
            }
            do {
                zzlmVar.zzg(this.zza.zzu());
                if (!this.zza.zzC()) {
                    i10 = this.zza.zzm();
                } else {
                    return;
                }
            } while (i10 == this.zzb);
        } else {
            int i12 = this.zzb & 7;
            if (i12 != 0) {
                if (i12 == 2) {
                    zzjb zzjbVar2 = this.zza;
                    int zzd2 = zzjbVar2.zzd() + zzjbVar2.zzn();
                    do {
                        list.add(Long.valueOf(this.zza.zzu()));
                    } while (this.zza.zzd() < zzd2);
                    zzR(zzd2);
                    return;
                }
                throw zzlc.zza();
            }
            do {
                list.add(Long.valueOf(this.zza.zzu()));
                if (!this.zza.zzC()) {
                    zzm = this.zza.zzm();
                } else {
                    return;
                }
            } while (zzm == this.zzb);
            i10 = zzm;
        }
        this.zzd = i10;
    }

    public final void zzK(List list, boolean z10) {
        String zzr;
        int zzm;
        int i10;
        if ((this.zzb & 7) == 2) {
            if ((list instanceof zzlj) && !z10) {
                zzlj zzljVar = (zzlj) list;
                do {
                    zzp();
                    zzljVar.zzb();
                    if (!this.zza.zzC()) {
                        i10 = this.zza.zzm();
                    } else {
                        return;
                    }
                } while (i10 == this.zzb);
            } else {
                do {
                    if (z10) {
                        zzr = zzs();
                    } else {
                        zzr = zzr();
                    }
                    list.add(zzr);
                    if (this.zza.zzC()) {
                        return;
                    } else {
                        zzm = this.zza.zzm();
                    }
                } while (zzm == this.zzb);
                i10 = zzm;
            }
            this.zzd = i10;
            return;
        }
        throw zzlc.zza();
    }

    @Override // com.google.android.recaptcha.internal.zzmj
    public final void zzL(List list) {
        int zzm;
        int i10;
        if (list instanceof zzkt) {
            zzkt zzktVar = (zzkt) list;
            int i11 = this.zzb & 7;
            if (i11 != 0) {
                if (i11 == 2) {
                    zzjb zzjbVar = this.zza;
                    int zzd = zzjbVar.zzd() + zzjbVar.zzn();
                    do {
                        zzktVar.zzh(this.zza.zzn());
                    } while (this.zza.zzd() < zzd);
                    zzR(zzd);
                    return;
                }
                throw zzlc.zza();
            }
            do {
                zzktVar.zzh(this.zza.zzn());
                if (!this.zza.zzC()) {
                    i10 = this.zza.zzm();
                } else {
                    return;
                }
            } while (i10 == this.zzb);
        } else {
            int i12 = this.zzb & 7;
            if (i12 != 0) {
                if (i12 == 2) {
                    zzjb zzjbVar2 = this.zza;
                    int zzd2 = zzjbVar2.zzd() + zzjbVar2.zzn();
                    do {
                        list.add(Integer.valueOf(this.zza.zzn()));
                    } while (this.zza.zzd() < zzd2);
                    zzR(zzd2);
                    return;
                }
                throw zzlc.zza();
            }
            do {
                list.add(Integer.valueOf(this.zza.zzn()));
                if (!this.zza.zzC()) {
                    zzm = this.zza.zzm();
                } else {
                    return;
                }
            } while (zzm == this.zzb);
            i10 = zzm;
        }
        this.zzd = i10;
    }

    @Override // com.google.android.recaptcha.internal.zzmj
    public final void zzM(List list) {
        int zzm;
        int i10;
        if (list instanceof zzlm) {
            zzlm zzlmVar = (zzlm) list;
            int i11 = this.zzb & 7;
            if (i11 != 0) {
                if (i11 == 2) {
                    zzjb zzjbVar = this.zza;
                    int zzd = zzjbVar.zzd() + zzjbVar.zzn();
                    do {
                        zzlmVar.zzg(this.zza.zzv());
                    } while (this.zza.zzd() < zzd);
                    zzR(zzd);
                    return;
                }
                throw zzlc.zza();
            }
            do {
                zzlmVar.zzg(this.zza.zzv());
                if (!this.zza.zzC()) {
                    i10 = this.zza.zzm();
                } else {
                    return;
                }
            } while (i10 == this.zzb);
        } else {
            int i12 = this.zzb & 7;
            if (i12 != 0) {
                if (i12 == 2) {
                    zzjb zzjbVar2 = this.zza;
                    int zzd2 = zzjbVar2.zzd() + zzjbVar2.zzn();
                    do {
                        list.add(Long.valueOf(this.zza.zzv()));
                    } while (this.zza.zzd() < zzd2);
                    zzR(zzd2);
                    return;
                }
                throw zzlc.zza();
            }
            do {
                list.add(Long.valueOf(this.zza.zzv()));
                if (!this.zza.zzC()) {
                    zzm = this.zza.zzm();
                } else {
                    return;
                }
            } while (zzm == this.zzb);
            i10 = zzm;
        }
        this.zzd = i10;
    }

    @Override // com.google.android.recaptcha.internal.zzmj
    public final boolean zzN() {
        zzS(0);
        return this.zza.zzD();
    }

    @Override // com.google.android.recaptcha.internal.zzmj
    public final boolean zzO() {
        int i10;
        if (!this.zza.zzC() && (i10 = this.zzb) != this.zzc) {
            return this.zza.zzE(i10);
        }
        return false;
    }

    @Override // com.google.android.recaptcha.internal.zzmj
    public final double zza() {
        zzS(1);
        return this.zza.zzb();
    }

    @Override // com.google.android.recaptcha.internal.zzmj
    public final float zzb() {
        zzS(5);
        return this.zza.zzc();
    }

    @Override // com.google.android.recaptcha.internal.zzmj
    public final int zzc() {
        int i10 = this.zzd;
        if (i10 != 0) {
            this.zzb = i10;
            this.zzd = 0;
        } else {
            i10 = this.zza.zzm();
            this.zzb = i10;
        }
        if (i10 != 0 && i10 != this.zzc) {
            return i10 >>> 3;
        }
        return a.e.API_PRIORITY_OTHER;
    }

    @Override // com.google.android.recaptcha.internal.zzmj
    public final int zzd() {
        return this.zzb;
    }

    @Override // com.google.android.recaptcha.internal.zzmj
    public final int zze() {
        zzS(0);
        return this.zza.zzf();
    }

    @Override // com.google.android.recaptcha.internal.zzmj
    public final int zzf() {
        zzS(5);
        return this.zza.zzg();
    }

    @Override // com.google.android.recaptcha.internal.zzmj
    public final int zzg() {
        zzS(0);
        return this.zza.zzh();
    }

    @Override // com.google.android.recaptcha.internal.zzmj
    public final int zzh() {
        zzS(5);
        return this.zza.zzk();
    }

    @Override // com.google.android.recaptcha.internal.zzmj
    public final int zzi() {
        zzS(0);
        return this.zza.zzl();
    }

    @Override // com.google.android.recaptcha.internal.zzmj
    public final int zzj() {
        zzS(0);
        return this.zza.zzn();
    }

    @Override // com.google.android.recaptcha.internal.zzmj
    public final long zzk() {
        zzS(1);
        return this.zza.zzo();
    }

    @Override // com.google.android.recaptcha.internal.zzmj
    public final long zzl() {
        zzS(0);
        return this.zza.zzp();
    }

    @Override // com.google.android.recaptcha.internal.zzmj
    public final long zzm() {
        zzS(1);
        return this.zza.zzt();
    }

    @Override // com.google.android.recaptcha.internal.zzmj
    public final long zzn() {
        zzS(0);
        return this.zza.zzu();
    }

    @Override // com.google.android.recaptcha.internal.zzmj
    public final long zzo() {
        zzS(0);
        return this.zza.zzv();
    }

    @Override // com.google.android.recaptcha.internal.zzmj
    public final zziv zzp() {
        zzS(2);
        return this.zza.zzw();
    }

    @Override // com.google.android.recaptcha.internal.zzmj
    public final String zzr() {
        zzS(2);
        return this.zza.zzx();
    }

    @Override // com.google.android.recaptcha.internal.zzmj
    public final String zzs() {
        zzS(2);
        return this.zza.zzy();
    }

    @Override // com.google.android.recaptcha.internal.zzmj
    public final void zzt(Object obj, zzmk zzmkVar, zzkd zzkdVar) {
        zzS(3);
        zzP(obj, zzmkVar, zzkdVar);
    }

    @Override // com.google.android.recaptcha.internal.zzmj
    public final void zzu(Object obj, zzmk zzmkVar, zzkd zzkdVar) {
        zzS(2);
        zzQ(obj, zzmkVar, zzkdVar);
    }

    @Override // com.google.android.recaptcha.internal.zzmj
    public final void zzv(List list) {
        int zzm;
        int i10;
        if (list instanceof zzim) {
            zzim zzimVar = (zzim) list;
            int i11 = this.zzb & 7;
            if (i11 != 0) {
                if (i11 == 2) {
                    zzjb zzjbVar = this.zza;
                    int zzd = zzjbVar.zzd() + zzjbVar.zzn();
                    do {
                        zzimVar.zze(this.zza.zzD());
                    } while (this.zza.zzd() < zzd);
                    zzR(zzd);
                    return;
                }
                throw zzlc.zza();
            }
            do {
                zzimVar.zze(this.zza.zzD());
                if (!this.zza.zzC()) {
                    i10 = this.zza.zzm();
                } else {
                    return;
                }
            } while (i10 == this.zzb);
        } else {
            int i12 = this.zzb & 7;
            if (i12 != 0) {
                if (i12 == 2) {
                    zzjb zzjbVar2 = this.zza;
                    int zzd2 = zzjbVar2.zzd() + zzjbVar2.zzn();
                    do {
                        list.add(Boolean.valueOf(this.zza.zzD()));
                    } while (this.zza.zzd() < zzd2);
                    zzR(zzd2);
                    return;
                }
                throw zzlc.zza();
            }
            do {
                list.add(Boolean.valueOf(this.zza.zzD()));
                if (!this.zza.zzC()) {
                    zzm = this.zza.zzm();
                } else {
                    return;
                }
            } while (zzm == this.zzb);
            i10 = zzm;
        }
        this.zzd = i10;
    }

    @Override // com.google.android.recaptcha.internal.zzmj
    public final void zzw(List list) {
        int zzm;
        if ((this.zzb & 7) != 2) {
            throw zzlc.zza();
        }
        do {
            list.add(zzp());
            if (this.zza.zzC()) {
                return;
            } else {
                zzm = this.zza.zzm();
            }
        } while (zzm == this.zzb);
        this.zzd = zzm;
    }

    @Override // com.google.android.recaptcha.internal.zzmj
    public final void zzx(List list) {
        int zzm;
        int i10;
        if (list instanceof zzjx) {
            zzjx zzjxVar = (zzjx) list;
            int i11 = this.zzb & 7;
            if (i11 != 1) {
                if (i11 == 2) {
                    int zzn = this.zza.zzn();
                    zzU(zzn);
                    int zzd = this.zza.zzd() + zzn;
                    do {
                        zzjxVar.zzf(this.zza.zzb());
                    } while (this.zza.zzd() < zzd);
                    return;
                }
                throw zzlc.zza();
            }
            do {
                zzjxVar.zzf(this.zza.zzb());
                if (!this.zza.zzC()) {
                    i10 = this.zza.zzm();
                } else {
                    return;
                }
            } while (i10 == this.zzb);
        } else {
            int i12 = this.zzb & 7;
            if (i12 != 1) {
                if (i12 == 2) {
                    int zzn2 = this.zza.zzn();
                    zzU(zzn2);
                    int zzd2 = this.zza.zzd() + zzn2;
                    do {
                        list.add(Double.valueOf(this.zza.zzb()));
                    } while (this.zza.zzd() < zzd2);
                    return;
                }
                throw zzlc.zza();
            }
            do {
                list.add(Double.valueOf(this.zza.zzb()));
                if (!this.zza.zzC()) {
                    zzm = this.zza.zzm();
                } else {
                    return;
                }
            } while (zzm == this.zzb);
            i10 = zzm;
        }
        this.zzd = i10;
    }

    @Override // com.google.android.recaptcha.internal.zzmj
    public final void zzy(List list) {
        int zzm;
        int i10;
        if (list instanceof zzkt) {
            zzkt zzktVar = (zzkt) list;
            int i11 = this.zzb & 7;
            if (i11 != 0) {
                if (i11 == 2) {
                    zzjb zzjbVar = this.zza;
                    int zzd = zzjbVar.zzd() + zzjbVar.zzn();
                    do {
                        zzktVar.zzh(this.zza.zzf());
                    } while (this.zza.zzd() < zzd);
                    zzR(zzd);
                    return;
                }
                throw zzlc.zza();
            }
            do {
                zzktVar.zzh(this.zza.zzf());
                if (!this.zza.zzC()) {
                    i10 = this.zza.zzm();
                } else {
                    return;
                }
            } while (i10 == this.zzb);
        } else {
            int i12 = this.zzb & 7;
            if (i12 != 0) {
                if (i12 == 2) {
                    zzjb zzjbVar2 = this.zza;
                    int zzd2 = zzjbVar2.zzd() + zzjbVar2.zzn();
                    do {
                        list.add(Integer.valueOf(this.zza.zzf()));
                    } while (this.zza.zzd() < zzd2);
                    zzR(zzd2);
                    return;
                }
                throw zzlc.zza();
            }
            do {
                list.add(Integer.valueOf(this.zza.zzf()));
                if (!this.zza.zzC()) {
                    zzm = this.zza.zzm();
                } else {
                    return;
                }
            } while (zzm == this.zzb);
            i10 = zzm;
        }
        this.zzd = i10;
    }

    @Override // com.google.android.recaptcha.internal.zzmj
    public final void zzz(List list) {
        int zzm;
        int i10;
        if (list instanceof zzkt) {
            zzkt zzktVar = (zzkt) list;
            int i11 = this.zzb & 7;
            if (i11 != 2) {
                if (i11 != 5) {
                    throw zzlc.zza();
                }
                do {
                    zzktVar.zzh(this.zza.zzg());
                    if (!this.zza.zzC()) {
                        i10 = this.zza.zzm();
                    } else {
                        return;
                    }
                } while (i10 == this.zzb);
            } else {
                int zzn = this.zza.zzn();
                zzT(zzn);
                int zzd = this.zza.zzd() + zzn;
                do {
                    zzktVar.zzh(this.zza.zzg());
                } while (this.zza.zzd() < zzd);
                return;
            }
        } else {
            int i12 = this.zzb & 7;
            if (i12 != 2) {
                if (i12 != 5) {
                    throw zzlc.zza();
                }
                do {
                    list.add(Integer.valueOf(this.zza.zzg()));
                    if (!this.zza.zzC()) {
                        zzm = this.zza.zzm();
                    } else {
                        return;
                    }
                } while (zzm == this.zzb);
                i10 = zzm;
            } else {
                int zzn2 = this.zza.zzn();
                zzT(zzn2);
                int zzd2 = this.zza.zzd() + zzn2;
                do {
                    list.add(Integer.valueOf(this.zza.zzg()));
                } while (this.zza.zzd() < zzd2);
                return;
            }
        }
        this.zzd = i10;
    }
}
