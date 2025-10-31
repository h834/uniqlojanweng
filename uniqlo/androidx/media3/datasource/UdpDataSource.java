package androidx.media3.datasource;

import android.net.Uri;
import e2.d;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* loaded from: classes.dex */
public final class UdpDataSource extends e2.a {

    /* renamed from: e, reason: collision with root package name */
    public final int f4351e;

    /* renamed from: f, reason: collision with root package name */
    public final byte[] f4352f;

    /* renamed from: g, reason: collision with root package name */
    public final DatagramPacket f4353g;
    public Uri h;

    /* renamed from: i, reason: collision with root package name */
    public DatagramSocket f4354i;

    /* renamed from: j, reason: collision with root package name */
    public MulticastSocket f4355j;

    /* renamed from: k, reason: collision with root package name */
    public InetAddress f4356k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f4357l;

    /* renamed from: m, reason: collision with root package name */
    public int f4358m;

    /* loaded from: classes.dex */
    public static final class UdpDataSourceException extends DataSourceException {
        public UdpDataSourceException(int i10, Exception exc) {
            super(i10, exc);
        }
    }

    public UdpDataSource() {
        super(true);
        this.f4351e = 8000;
        byte[] bArr = new byte[2000];
        this.f4352f = bArr;
        this.f4353g = new DatagramPacket(bArr, 0, 2000);
    }

    @Override // androidx.media3.datasource.a
    public final long a(d dVar) {
        Uri uri = dVar.f12412a;
        this.h = uri;
        String host = uri.getHost();
        host.getClass();
        int port = this.h.getPort();
        p(dVar);
        try {
            this.f4356k = InetAddress.getByName(host);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.f4356k, port);
            if (this.f4356k.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.f4355j = multicastSocket;
                multicastSocket.joinGroup(this.f4356k);
                this.f4354i = this.f4355j;
            } else {
                this.f4354i = new DatagramSocket(inetSocketAddress);
            }
            this.f4354i.setSoTimeout(this.f4351e);
            this.f4357l = true;
            q(dVar);
            return -1L;
        } catch (IOException e10) {
            throw new UdpDataSourceException(2001, e10);
        } catch (SecurityException e11) {
            throw new UdpDataSourceException(2006, e11);
        }
    }

    @Override // androidx.media3.datasource.a
    public final void close() {
        this.h = null;
        MulticastSocket multicastSocket = this.f4355j;
        if (multicastSocket != null) {
            try {
                InetAddress inetAddress = this.f4356k;
                inetAddress.getClass();
                multicastSocket.leaveGroup(inetAddress);
            } catch (IOException unused) {
            }
            this.f4355j = null;
        }
        DatagramSocket datagramSocket = this.f4354i;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f4354i = null;
        }
        this.f4356k = null;
        this.f4358m = 0;
        if (this.f4357l) {
            this.f4357l = false;
            o();
        }
    }

    @Override // androidx.media3.datasource.a
    public final Uri getUri() {
        return this.h;
    }

    @Override // a2.h
    public final int read(byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return 0;
        }
        int i12 = this.f4358m;
        DatagramPacket datagramPacket = this.f4353g;
        if (i12 == 0) {
            try {
                DatagramSocket datagramSocket = this.f4354i;
                datagramSocket.getClass();
                datagramSocket.receive(datagramPacket);
                int length = datagramPacket.getLength();
                this.f4358m = length;
                n(length);
            } catch (SocketTimeoutException e10) {
                throw new UdpDataSourceException(2002, e10);
            } catch (IOException e11) {
                throw new UdpDataSourceException(2001, e11);
            }
        }
        int length2 = datagramPacket.getLength();
        int i13 = this.f4358m;
        int min = Math.min(i13, i11);
        System.arraycopy(this.f4352f, length2 - i13, bArr, i10, min);
        this.f4358m -= min;
        return min;
    }
}
