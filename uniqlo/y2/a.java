package y2;

import ag.x;
import android.os.SystemClock;
import androidx.media3.exoplayer.dash.DashMediaSource;
import androidx.media3.exoplayer.upstream.Loader;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import d2.k;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.ConcurrentModificationException;

/* compiled from: SntpClient.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f36476a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final Object f36477b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static boolean f36478c;

    /* renamed from: d, reason: collision with root package name */
    public static long f36479d;

    /* compiled from: SntpClient.java */
    /* renamed from: y2.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0525a {
    }

    public static long a() {
        DatagramSocket datagramSocket;
        synchronized (f36477b) {
        }
        InetAddress byName = InetAddress.getByName("time.android.com");
        DatagramSocket datagramSocket2 = new DatagramSocket();
        try {
            datagramSocket2.setSoTimeout(10000);
            byte[] bArr = new byte[48];
            DatagramPacket datagramPacket = new DatagramPacket(bArr, 48, byName, 123);
            bArr[0] = 27;
            long currentTimeMillis = System.currentTimeMillis();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (currentTimeMillis == 0) {
                Arrays.fill(bArr, 40, 48, (byte) 0);
                datagramSocket = datagramSocket2;
            } else {
                long j10 = currentTimeMillis / 1000;
                long j11 = currentTimeMillis - (j10 * 1000);
                long j12 = j10 + 2208988800L;
                bArr[40] = (byte) (j12 >> 24);
                bArr[41] = (byte) (j12 >> 16);
                datagramSocket = datagramSocket2;
                try {
                    bArr[42] = (byte) (j12 >> 8);
                    bArr[43] = (byte) (j12 >> 0);
                    long j13 = (j11 * 4294967296L) / 1000;
                    bArr[44] = (byte) (j13 >> 24);
                    bArr[45] = (byte) (j13 >> 16);
                    bArr[46] = (byte) (j13 >> 8);
                    bArr[47] = (byte) (Math.random() * 255.0d);
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    try {
                        datagramSocket.close();
                        throw th3;
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                        throw th3;
                    }
                }
            }
            datagramSocket.send(datagramPacket);
            datagramSocket.receive(new DatagramPacket(bArr, 48));
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            long j14 = (elapsedRealtime2 - elapsedRealtime) + currentTimeMillis;
            byte b9 = bArr[0];
            int i10 = bArr[1] & 255;
            long d5 = d(bArr, 24);
            long d10 = d(bArr, 32);
            long d11 = d(bArr, 40);
            b((byte) ((b9 >> 6) & 3), (byte) (b9 & 7), i10, d11);
            long j15 = (j14 + (((d11 - j14) + (d10 - d5)) / 2)) - elapsedRealtime2;
            datagramSocket.close();
            return j15;
        } catch (Throwable th5) {
            th = th5;
            datagramSocket = datagramSocket2;
        }
    }

    public static void b(byte b9, byte b10, int i10, long j10) {
        if (b9 != 3) {
            if (b10 != 4 && b10 != 5) {
                throw new IOException(x.f("SNTP: Untrusted mode: ", b10));
            }
            if (i10 != 0 && i10 <= 15) {
                if (j10 != 0) {
                    return;
                } else {
                    throw new IOException("SNTP: Zero transmitTime");
                }
            }
            throw new IOException(x.f("SNTP: Untrusted stratum: ", i10));
        }
        throw new IOException("SNTP: Unsynchronized server");
    }

    public static long c(byte[] bArr, int i10) {
        int i11 = bArr[i10];
        int i12 = bArr[i10 + 1];
        int i13 = bArr[i10 + 2];
        int i14 = bArr[i10 + 3];
        if ((i11 & 128) == 128) {
            i11 = (i11 & ModuleDescriptor.MODULE_VERSION) + 128;
        }
        if ((i12 & 128) == 128) {
            i12 = (i12 & ModuleDescriptor.MODULE_VERSION) + 128;
        }
        if ((i13 & 128) == 128) {
            i13 = (i13 & ModuleDescriptor.MODULE_VERSION) + 128;
        }
        if ((i14 & 128) == 128) {
            i14 = (i14 & ModuleDescriptor.MODULE_VERSION) + 128;
        }
        return (i11 << 24) + (i12 << 16) + (i13 << 8) + i14;
    }

    public static long d(byte[] bArr, int i10) {
        long c10 = c(bArr, i10);
        long c11 = c(bArr, i10 + 4);
        if (c10 == 0 && c11 == 0) {
            return 0L;
        }
        return ((c11 * 1000) / 4294967296L) + ((c10 - 2208988800L) * 1000);
    }

    /* compiled from: SntpClient.java */
    /* loaded from: classes.dex */
    public static final class c implements Loader.d {
        @Override // androidx.media3.exoplayer.upstream.Loader.d
        public final void a() {
            synchronized (a.f36476a) {
                Object obj = a.f36477b;
                synchronized (obj) {
                    try {
                        if (a.f36478c) {
                            return;
                        }
                        long a10 = a.a();
                        synchronized (obj) {
                            a.f36479d = a10;
                            a.f36478c = true;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.d
        public final void b() {
        }
    }

    /* compiled from: SntpClient.java */
    /* loaded from: classes.dex */
    public static final class b implements Loader.a<Loader.d> {

        /* renamed from: a, reason: collision with root package name */
        public final InterfaceC0525a f36480a;

        public b(DashMediaSource.a aVar) {
            this.f36480a = aVar;
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.a
        public final Loader.b k(Loader.d dVar, long j10, long j11, IOException iOException, int i10) {
            InterfaceC0525a interfaceC0525a = this.f36480a;
            if (interfaceC0525a != null) {
                DashMediaSource dashMediaSource = DashMediaSource.this;
                dashMediaSource.getClass();
                k.d("DashMediaSource", "Failed to resolve time offset.", iOException);
                dashMediaSource.A(true);
            }
            return Loader.f5203e;
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.a
        public final void s(Loader.d dVar, long j10, long j11) {
            boolean z10;
            long j12;
            InterfaceC0525a interfaceC0525a = this.f36480a;
            if (interfaceC0525a != null) {
                Object obj = a.f36477b;
                synchronized (obj) {
                    z10 = a.f36478c;
                }
                if (!z10) {
                    IOException iOException = new IOException(new ConcurrentModificationException());
                    DashMediaSource dashMediaSource = DashMediaSource.this;
                    dashMediaSource.getClass();
                    k.d("DashMediaSource", "Failed to resolve time offset.", iOException);
                    dashMediaSource.A(true);
                    return;
                }
                DashMediaSource dashMediaSource2 = DashMediaSource.this;
                synchronized (obj) {
                    if (a.f36478c) {
                        j12 = a.f36479d;
                    } else {
                        j12 = -9223372036854775807L;
                    }
                }
                dashMediaSource2.T = j12;
                dashMediaSource2.A(true);
            }
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.a
        public final void v(Loader.d dVar, long j10, long j11, boolean z10) {
        }
    }
}
