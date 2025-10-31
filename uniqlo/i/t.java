package i;

/* compiled from: TwilightCalculator.java */
/* loaded from: classes.dex */
public final class t {

    /* renamed from: d, reason: collision with root package name */
    public static t f16702d;

    /* renamed from: a, reason: collision with root package name */
    public long f16703a;

    /* renamed from: b, reason: collision with root package name */
    public long f16704b;

    /* renamed from: c, reason: collision with root package name */
    public int f16705c;

    public final void a(long j10, double d5, double d10) {
        double d11 = (0.01720197f * (((float) (j10 - 946728000000L)) / 8.64E7f)) + 6.24006f;
        double sin = (Math.sin(r4 * 3.0f) * 5.236000106378924E-6d) + (Math.sin(2.0f * r4) * 3.4906598739326E-4d) + (Math.sin(d11) * 0.03341960161924362d) + d11 + 1.796593063d + 3.141592653589793d;
        double sin2 = (Math.sin(2.0d * sin) * (-0.0069d)) + (Math.sin(d11) * 0.0053d) + ((float) Math.round((r3 - 9.0E-4f) - r7)) + 9.0E-4f + ((-d10) / 360.0d);
        double asin = Math.asin(Math.sin(0.4092797040939331d) * Math.sin(sin));
        double d12 = 0.01745329238474369d * d5;
        double sin3 = (Math.sin(-0.10471975803375244d) - (Math.sin(asin) * Math.sin(d12))) / (Math.cos(asin) * Math.cos(d12));
        if (sin3 >= 1.0d) {
            this.f16705c = 1;
            this.f16703a = -1L;
            this.f16704b = -1L;
        } else {
            if (sin3 <= -1.0d) {
                this.f16705c = 0;
                this.f16703a = -1L;
                this.f16704b = -1L;
                return;
            }
            double acos = (float) (Math.acos(sin3) / 6.283185307179586d);
            this.f16703a = Math.round((sin2 + acos) * 8.64E7d) + 946728000000L;
            long round = Math.round((sin2 - acos) * 8.64E7d) + 946728000000L;
            this.f16704b = round;
            if (round < j10 && this.f16703a > j10) {
                this.f16705c = 0;
            } else {
                this.f16705c = 1;
            }
        }
    }
}
