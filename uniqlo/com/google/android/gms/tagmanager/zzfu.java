package com.google.android.gms.tagmanager;

/* compiled from: com.google.android.gms:play-services-tagmanager-v4-impl@@17.0.1 */
/* loaded from: classes.dex */
final class zzfu extends Number implements Comparable<zzfu> {
    private double zza;
    private long zzb;
    private final boolean zzc = true;

    private zzfu(long j10) {
        this.zzb = j10;
    }

    public static zzfu zzd(long j10) {
        return new zzfu(j10);
    }

    @Override // java.lang.Number
    public final byte byteValue() {
        return (byte) zzb();
    }

    @Override // java.lang.Number
    public final double doubleValue() {
        if (this.zzc) {
            return this.zzb;
        }
        return this.zza;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof zzfu) && compareTo((zzfu) obj) == 0) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Number
    public final float floatValue() {
        return (float) doubleValue();
    }

    public final int hashCode() {
        return new Long(zzb()).hashCode();
    }

    @Override // java.lang.Number
    public final int intValue() {
        return (int) zzb();
    }

    @Override // java.lang.Number
    public final long longValue() {
        return zzb();
    }

    @Override // java.lang.Number
    public final short shortValue() {
        return (short) zzb();
    }

    public final String toString() {
        if (this.zzc) {
            return Long.toString(this.zzb);
        }
        return Double.toString(this.zza);
    }

    @Override // java.lang.Comparable
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final int compareTo(zzfu zzfuVar) {
        if (this.zzc && zzfuVar.zzc) {
            return new Long(this.zzb).compareTo(Long.valueOf(zzfuVar.zzb));
        }
        return Double.compare(doubleValue(), zzfuVar.doubleValue());
    }

    public final long zzb() {
        if (this.zzc) {
            return this.zzb;
        }
        return (long) this.zza;
    }

    public final boolean zzf() {
        if (!this.zzc) {
            return true;
        }
        return false;
    }

    public final boolean zzg() {
        return this.zzc;
    }
}
