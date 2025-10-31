package com.google.firebase.perf.util;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: StorageUnit.java */
/* loaded from: classes2.dex */
public abstract class j {
    long numBytes;
    public static final j TERABYTES = new a("TERABYTES", 0, 1099511627776L);
    public static final j GIGABYTES = new j("GIGABYTES", 1, 1073741824) { // from class: com.google.firebase.perf.util.j.b
        {
            a aVar = null;
        }

        @Override // com.google.firebase.perf.util.j
        public long convert(long j10, j jVar) {
            return jVar.toGigabytes(j10);
        }
    };
    public static final j MEGABYTES = new j("MEGABYTES", 2, 1048576) { // from class: com.google.firebase.perf.util.j.c
        {
            a aVar = null;
        }

        @Override // com.google.firebase.perf.util.j
        public long convert(long j10, j jVar) {
            return jVar.toMegabytes(j10);
        }
    };
    public static final j KILOBYTES = new j("KILOBYTES", 3, 1024) { // from class: com.google.firebase.perf.util.j.d
        {
            a aVar = null;
        }

        @Override // com.google.firebase.perf.util.j
        public long convert(long j10, j jVar) {
            return jVar.toKilobytes(j10);
        }
    };
    public static final j BYTES = new j("BYTES", 4, 1) { // from class: com.google.firebase.perf.util.j.e
        {
            a aVar = null;
        }

        @Override // com.google.firebase.perf.util.j
        public long convert(long j10, j jVar) {
            return jVar.toBytes(j10);
        }
    };
    private static final /* synthetic */ j[] $VALUES = $values();

    /* compiled from: StorageUnit.java */
    /* loaded from: classes2.dex */
    public enum a extends j {
        public a(String str, int i10, long j10) {
            super(str, i10, j10, null);
        }

        @Override // com.google.firebase.perf.util.j
        public long convert(long j10, j jVar) {
            return jVar.toTerabytes(j10);
        }
    }

    private static /* synthetic */ j[] $values() {
        return new j[]{TERABYTES, GIGABYTES, MEGABYTES, KILOBYTES, BYTES};
    }

    public /* synthetic */ j(String str, int i10, long j10, a aVar) {
        this(str, i10, j10);
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) $VALUES.clone();
    }

    public abstract long convert(long j10, j jVar);

    public long toBytes(long j10) {
        return j10 * this.numBytes;
    }

    public long toGigabytes(long j10) {
        return (j10 * this.numBytes) / GIGABYTES.numBytes;
    }

    public long toKilobytes(long j10) {
        return (j10 * this.numBytes) / KILOBYTES.numBytes;
    }

    public long toMegabytes(long j10) {
        return (j10 * this.numBytes) / MEGABYTES.numBytes;
    }

    public long toTerabytes(long j10) {
        return (j10 * this.numBytes) / TERABYTES.numBytes;
    }

    private j(String str, int i10, long j10) {
        this.numBytes = j10;
    }
}
