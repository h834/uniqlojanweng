package okhttp3.internal.connection;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Address;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.HttpUrl;
import okhttp3.Route;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RouteSelector;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;
import org.jetbrains.annotations.NotNull;
import zr.u;

/* compiled from: ExchangeFinder.kt */
@Metadata
/* loaded from: classes2.dex */
public final class ExchangeFinder {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final RealConnectionPool f26281a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Address f26282b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final RealCall f26283c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final EventListener f26284d;

    /* renamed from: e, reason: collision with root package name */
    public RouteSelector.Selection f26285e;

    /* renamed from: f, reason: collision with root package name */
    public RouteSelector f26286f;

    /* renamed from: g, reason: collision with root package name */
    public int f26287g;
    public int h;

    /* renamed from: i, reason: collision with root package name */
    public int f26288i;

    /* renamed from: j, reason: collision with root package name */
    public Route f26289j;

    public ExchangeFinder(@NotNull RealConnectionPool connectionPool, @NotNull Address address, @NotNull RealCall call, @NotNull EventListener eventListener) {
        Intrinsics.checkNotNullParameter(connectionPool, "connectionPool");
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        this.f26281a = connectionPool;
        this.f26282b = address;
        this.f26283c = call;
        this.f26284d = eventListener;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0328 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final RealConnection a(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
        boolean z12;
        List<Route> list;
        boolean z13;
        String hostName;
        int i14;
        boolean z14;
        boolean contains;
        RouteDatabase routeDatabase;
        boolean z15;
        boolean a10;
        Socket j10;
        while (!this.f26283c.f26304x) {
            RealConnection realConnection = this.f26283c.f26299r;
            boolean z16 = false;
            boolean z17 = true;
            if (realConnection != null) {
                synchronized (realConnection) {
                    if (!realConnection.f26319j && b(realConnection.f26312b.f26159a.f25896i)) {
                        j10 = null;
                        Unit unit = Unit.f21786a;
                    }
                    j10 = this.f26283c.j();
                    Unit unit2 = Unit.f21786a;
                }
                if (this.f26283c.f26299r != null) {
                    if (j10 == null) {
                        z16 = true;
                    }
                    if (!z16) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    z15 = z11;
                    if (realConnection.i(z15)) {
                        return realConnection;
                    }
                    realConnection.k();
                    if (this.f26289j == null) {
                        RouteSelector.Selection selection = this.f26285e;
                        if (selection == null) {
                            a10 = true;
                        } else {
                            a10 = selection.a();
                        }
                        if (a10) {
                            continue;
                        } else {
                            RouteSelector routeSelector = this.f26286f;
                            if (routeSelector != null) {
                                z17 = routeSelector.a();
                            }
                            if (!z17) {
                                throw new IOException("exhausted all routes");
                            }
                        }
                    }
                } else {
                    if (j10 != null) {
                        Util.d(j10);
                    }
                    this.f26284d.l(this.f26283c, realConnection);
                }
            }
            this.f26287g = 0;
            this.h = 0;
            this.f26288i = 0;
            if (this.f26281a.a(this.f26282b, this.f26283c, null, false)) {
                realConnection = this.f26283c.f26299r;
                Intrinsics.c(realConnection);
                this.f26284d.k(this.f26283c, realConnection);
            } else {
                Route route = this.f26289j;
                try {
                    if (route != null) {
                        this.f26289j = null;
                    } else {
                        RouteSelector.Selection selection2 = this.f26285e;
                        if (selection2 != null && selection2.a()) {
                            RouteSelector.Selection selection3 = this.f26285e;
                            Intrinsics.c(selection3);
                            if (selection3.a()) {
                                int i15 = selection3.f26350b;
                                selection3.f26350b = i15 + 1;
                                route = selection3.f26349a.get(i15);
                            } else {
                                throw new NoSuchElementException();
                            }
                        } else {
                            RouteSelector routeSelector2 = this.f26286f;
                            if (routeSelector2 == null) {
                                Address address = this.f26282b;
                                RealCall realCall = this.f26283c;
                                routeSelector2 = new RouteSelector(address, realCall.f26290a.L, realCall, this.f26284d);
                                this.f26286f = routeSelector2;
                            }
                            if (routeSelector2.a()) {
                                ArrayList arrayList = new ArrayList();
                                do {
                                    if (routeSelector2.f26347f < routeSelector2.f26346e.size()) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    if (!z12) {
                                        break;
                                    }
                                    if (routeSelector2.f26347f < routeSelector2.f26346e.size()) {
                                        z13 = true;
                                    } else {
                                        z13 = false;
                                    }
                                    Address address2 = routeSelector2.f26342a;
                                    if (z13) {
                                        List<? extends Proxy> list2 = routeSelector2.f26346e;
                                        int i16 = routeSelector2.f26347f;
                                        routeSelector2.f26347f = i16 + 1;
                                        Proxy proxy = list2.get(i16);
                                        ArrayList arrayList2 = new ArrayList();
                                        routeSelector2.f26348g = arrayList2;
                                        if (proxy.type() != Proxy.Type.DIRECT && proxy.type() != Proxy.Type.SOCKS) {
                                            SocketAddress proxyAddress = proxy.address();
                                            if (proxyAddress instanceof InetSocketAddress) {
                                                Intrinsics.checkNotNullExpressionValue(proxyAddress, "proxyAddress");
                                                InetSocketAddress inetSocketAddress = (InetSocketAddress) proxyAddress;
                                                RouteSelector.f26341i.getClass();
                                                Intrinsics.checkNotNullParameter(inetSocketAddress, "<this>");
                                                InetAddress address3 = inetSocketAddress.getAddress();
                                                if (address3 == null) {
                                                    hostName = inetSocketAddress.getHostName();
                                                    Intrinsics.checkNotNullExpressionValue(hostName, "hostName");
                                                } else {
                                                    hostName = address3.getHostAddress();
                                                    Intrinsics.checkNotNullExpressionValue(hostName, "address.hostAddress");
                                                }
                                                i14 = inetSocketAddress.getPort();
                                            } else {
                                                throw new IllegalArgumentException(Intrinsics.i(proxyAddress.getClass(), "Proxy.address() is not an InetSocketAddress: ").toString());
                                            }
                                        } else {
                                            HttpUrl httpUrl = address2.f25896i;
                                            hostName = httpUrl.f26033d;
                                            i14 = httpUrl.f26034e;
                                        }
                                        if (1 <= i14 && i14 < 65536) {
                                            z14 = true;
                                        } else {
                                            z14 = false;
                                        }
                                        if (z14) {
                                            if (proxy.type() == Proxy.Type.SOCKS) {
                                                arrayList2.add(InetSocketAddress.createUnresolved(hostName, i14));
                                            } else {
                                                EventListener eventListener = routeSelector2.f26345d;
                                                Call call = routeSelector2.f26344c;
                                                eventListener.n(call, hostName);
                                                List<InetAddress> a11 = address2.f25889a.a(hostName);
                                                if (!a11.isEmpty()) {
                                                    eventListener.m(call, hostName, a11);
                                                    Iterator<InetAddress> it = a11.iterator();
                                                    while (it.hasNext()) {
                                                        arrayList2.add(new InetSocketAddress(it.next(), i14));
                                                    }
                                                } else {
                                                    throw new UnknownHostException(address2.f25889a + " returned no addresses for " + hostName);
                                                }
                                            }
                                            Iterator<? extends InetSocketAddress> it2 = routeSelector2.f26348g.iterator();
                                            while (it2.hasNext()) {
                                                Route route2 = new Route(routeSelector2.f26342a, proxy, it2.next());
                                                RouteDatabase routeDatabase2 = routeSelector2.f26343b;
                                                synchronized (routeDatabase2) {
                                                    Intrinsics.checkNotNullParameter(route2, "route");
                                                    contains = routeDatabase2.f26338a.contains(route2);
                                                }
                                                if (contains) {
                                                    routeSelector2.h.add(route2);
                                                } else {
                                                    arrayList.add(route2);
                                                }
                                            }
                                        } else {
                                            throw new SocketException("No route to " + hostName + ':' + i14 + "; port is out of range");
                                        }
                                    } else {
                                        throw new SocketException("No route to " + address2.f25896i.f26033d + "; exhausted proxy configurations: " + routeSelector2.f26346e);
                                    }
                                } while (!(!arrayList.isEmpty()));
                                if (arrayList.isEmpty()) {
                                    u.l(routeSelector2.h, arrayList);
                                    routeSelector2.h.clear();
                                }
                                RouteSelector.Selection selection4 = new RouteSelector.Selection(arrayList);
                                this.f26285e = selection4;
                                list = selection4.f26349a;
                                if (!this.f26283c.f26304x) {
                                    if (this.f26281a.a(this.f26282b, this.f26283c, list, false)) {
                                        realConnection = this.f26283c.f26299r;
                                        Intrinsics.c(realConnection);
                                        this.f26284d.k(this.f26283c, realConnection);
                                    } else if (selection4.a()) {
                                        int i17 = selection4.f26350b;
                                        selection4.f26350b = i17 + 1;
                                        route = selection4.f26349a.get(i17);
                                        RealConnection connection = new RealConnection(this.f26281a, route);
                                        this.f26283c.f26306z = connection;
                                        connection.c(i10, i11, i12, i13, z10, this.f26283c, this.f26284d);
                                        this.f26283c.f26306z = null;
                                        routeDatabase = this.f26283c.f26290a.L;
                                        Route route3 = connection.f26312b;
                                        synchronized (routeDatabase) {
                                            Intrinsics.checkNotNullParameter(route3, "route");
                                            routeDatabase.f26338a.remove(route3);
                                        }
                                        if (this.f26281a.a(this.f26282b, this.f26283c, list, true)) {
                                            RealConnection realConnection2 = this.f26283c.f26299r;
                                            Intrinsics.c(realConnection2);
                                            this.f26289j = route;
                                            Socket socket = connection.f26314d;
                                            Intrinsics.c(socket);
                                            Util.d(socket);
                                            this.f26284d.k(this.f26283c, realConnection2);
                                            realConnection = realConnection2;
                                        } else {
                                            synchronized (connection) {
                                                RealConnectionPool realConnectionPool = this.f26281a;
                                                realConnectionPool.getClass();
                                                Intrinsics.checkNotNullParameter(connection, "connection");
                                                byte[] bArr = Util.f26162a;
                                                realConnectionPool.f26336e.add(connection);
                                                realConnectionPool.f26334c.c(realConnectionPool.f26335d, 0L);
                                                this.f26283c.c(connection);
                                                Unit unit3 = Unit.f21786a;
                                            }
                                            this.f26284d.k(this.f26283c, connection);
                                            z15 = z11;
                                            realConnection = connection;
                                            if (realConnection.i(z15)) {
                                            }
                                        }
                                    } else {
                                        throw new NoSuchElementException();
                                    }
                                } else {
                                    throw new IOException("Canceled");
                                }
                            } else {
                                throw new NoSuchElementException();
                            }
                        }
                    }
                    connection.c(i10, i11, i12, i13, z10, this.f26283c, this.f26284d);
                    this.f26283c.f26306z = null;
                    routeDatabase = this.f26283c.f26290a.L;
                    Route route32 = connection.f26312b;
                    synchronized (routeDatabase) {
                    }
                } catch (Throwable th2) {
                    this.f26283c.f26306z = null;
                    throw th2;
                }
                list = null;
                RealConnection connection2 = new RealConnection(this.f26281a, route);
                this.f26283c.f26306z = connection2;
            }
            z15 = z11;
            if (realConnection.i(z15)) {
            }
        }
        throw new IOException("Canceled");
    }

    public final boolean b(@NotNull HttpUrl url) {
        Intrinsics.checkNotNullParameter(url, "url");
        HttpUrl httpUrl = this.f26282b.f25896i;
        if (url.f26034e == httpUrl.f26034e && Intrinsics.a(url.f26033d, httpUrl.f26033d)) {
            return true;
        }
        return false;
    }

    public final void c(@NotNull IOException e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
        this.f26289j = null;
        if ((e10 instanceof StreamResetException) && ((StreamResetException) e10).f26553a == ErrorCode.REFUSED_STREAM) {
            this.f26287g++;
        } else if (e10 instanceof ConnectionShutdownException) {
            this.h++;
        } else {
            this.f26288i++;
        }
    }
}
