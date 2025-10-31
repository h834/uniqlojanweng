package g3;

import androidx.media3.common.ParserException;
import g3.b;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;
import xd.n0;
import xd.t;

/* compiled from: XmpMotionPhotoDescriptionParser.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f14591a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* renamed from: b, reason: collision with root package name */
    public static final String[] f14592b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* renamed from: c, reason: collision with root package name */
    public static final String[] f14593c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0047, code lost:
    
        if (java.lang.Integer.parseInt(r9) == 1) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0066, code lost:
    
        if (r7 == (-1)) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static b a(String str) {
        boolean z10;
        long j10;
        XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
        newPullParser.setInput(new StringReader(str));
        newPullParser.next();
        if (nd.d.i(newPullParser, "x:xmpmeta")) {
            t.b bVar = t.f35504b;
            n0 n0Var = n0.f35468e;
            long j11 = -9223372036854775807L;
            do {
                newPullParser.next();
                if (nd.d.i(newPullParser, "rdf:Description")) {
                    String[] strArr = f14591a;
                    int i10 = 0;
                    int i11 = 0;
                    while (true) {
                        if (i11 >= 4) {
                            break;
                        }
                        String d5 = nd.d.d(newPullParser, strArr[i11]);
                        if (d5 != null) {
                            z10 = true;
                        } else {
                            i11++;
                        }
                    }
                    z10 = false;
                    if (!z10) {
                        return null;
                    }
                    String[] strArr2 = f14592b;
                    int i12 = 0;
                    while (true) {
                        if (i12 >= 4) {
                            break;
                        }
                        String d10 = nd.d.d(newPullParser, strArr2[i12]);
                        if (d10 != null) {
                            j10 = Long.parseLong(d10);
                        } else {
                            i12++;
                        }
                    }
                    j10 = -9223372036854775807L;
                    String[] strArr3 = f14593c;
                    while (true) {
                        if (i10 < 2) {
                            String d11 = nd.d.d(newPullParser, strArr3[i10]);
                            if (d11 != null) {
                                n0Var = t.x(new b.a(0L, 0L, "image/jpeg"), new b.a(Long.parseLong(d11), 0L, "video/mp4"));
                                break;
                            }
                            i10++;
                        } else {
                            t.b bVar2 = t.f35504b;
                            n0Var = n0.f35468e;
                            break;
                        }
                    }
                    j11 = j10;
                } else if (nd.d.i(newPullParser, "Container:Directory")) {
                    n0Var = b(newPullParser, "Container", "Item");
                } else if (nd.d.i(newPullParser, "GContainer:Directory")) {
                    n0Var = b(newPullParser, "GContainer", "GContainerItem");
                }
            } while (!nd.d.e(newPullParser, "x:xmpmeta"));
            if (n0Var.isEmpty()) {
                return null;
            }
            return new b(j11, n0Var);
        }
        throw ParserException.a("Couldn't find xmp metadata", null);
    }

    public static n0 b(XmlPullParser xmlPullParser, String str, String str2) {
        long j10;
        long j11;
        t.b bVar = t.f35504b;
        t.a aVar = new t.a();
        String concat = str.concat(":Item");
        String concat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (nd.d.i(xmlPullParser, concat)) {
                String concat3 = str2.concat(":Mime");
                String concat4 = str2.concat(":Semantic");
                String concat5 = str2.concat(":Length");
                String concat6 = str2.concat(":Padding");
                String d5 = nd.d.d(xmlPullParser, concat3);
                String d10 = nd.d.d(xmlPullParser, concat4);
                String d11 = nd.d.d(xmlPullParser, concat5);
                String d12 = nd.d.d(xmlPullParser, concat6);
                if (d5 != null && d10 != null) {
                    if (d11 != null) {
                        j10 = Long.parseLong(d11);
                    } else {
                        j10 = 0;
                    }
                    if (d12 != null) {
                        j11 = Long.parseLong(d12);
                    } else {
                        j11 = 0;
                    }
                    aVar.b(new b.a(j10, j11, d5));
                } else {
                    return n0.f35468e;
                }
            }
        } while (!nd.d.e(xmlPullParser, concat2));
        return aVar.e();
    }
}
