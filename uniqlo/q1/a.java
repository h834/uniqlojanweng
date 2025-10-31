package q1;

import a0.f;
import ag.x;
import android.content.res.AssetManager;
import android.util.Log;
import androidx.annotation.NonNull;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.TimeZone;
import java.util.regex.Pattern;

/* compiled from: ExifInterface.java */
/* loaded from: classes.dex */
public final class a {
    public static final HashMap<Integer, Integer> A;
    public static final Charset B;
    public static final byte[] C;

    /* renamed from: k, reason: collision with root package name */
    public static final List<Integer> f27976k = Arrays.asList(1, 6, 3, 8);

    /* renamed from: l, reason: collision with root package name */
    public static final List<Integer> f27977l = Arrays.asList(2, 7, 4, 5);

    /* renamed from: m, reason: collision with root package name */
    public static final int[] f27978m = {8, 8, 8};

    /* renamed from: n, reason: collision with root package name */
    public static final int[] f27979n = {8};

    /* renamed from: o, reason: collision with root package name */
    public static final byte[] f27980o = {-1, -40, -1};

    /* renamed from: p, reason: collision with root package name */
    public static final byte[] f27981p = {79, 76, 89, 77, 80, 0};

    /* renamed from: q, reason: collision with root package name */
    public static final byte[] f27982q = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};

    /* renamed from: r, reason: collision with root package name */
    public static final String[] f27983r = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE"};

    /* renamed from: s, reason: collision with root package name */
    public static final int[] f27984s = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};

    /* renamed from: t, reason: collision with root package name */
    public static final byte[] f27985t = {65, 83, 67, 73, 73, 0, 0, 0};
    public static final c u;

    /* renamed from: v, reason: collision with root package name */
    public static final c[][] f27986v;

    /* renamed from: w, reason: collision with root package name */
    public static final c[] f27987w;

    /* renamed from: x, reason: collision with root package name */
    public static final HashMap<Integer, c>[] f27988x;

    /* renamed from: y, reason: collision with root package name */
    public static final HashMap<String, c>[] f27989y;

    /* renamed from: z, reason: collision with root package name */
    public static final HashSet<String> f27990z;

    /* renamed from: a, reason: collision with root package name */
    public final AssetManager.AssetInputStream f27991a;

    /* renamed from: b, reason: collision with root package name */
    public int f27992b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap<String, b>[] f27993c;

    /* renamed from: d, reason: collision with root package name */
    public final HashSet f27994d;

    /* renamed from: e, reason: collision with root package name */
    public ByteOrder f27995e;

    /* renamed from: f, reason: collision with root package name */
    public int f27996f;

    /* renamed from: g, reason: collision with root package name */
    public int f27997g;
    public int h;

    /* renamed from: i, reason: collision with root package name */
    public int f27998i;

    /* renamed from: j, reason: collision with root package name */
    public int f27999j;

    /* compiled from: ExifInterface.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final int f28006a;

        /* renamed from: b, reason: collision with root package name */
        public final int f28007b;

        /* renamed from: c, reason: collision with root package name */
        public final byte[] f28008c;

        public b(byte[] bArr, int i10, int i11) {
            this.f28006a = i10;
            this.f28007b = i11;
            this.f28008c = bArr;
        }

        public static b a(String str) {
            byte[] bytes = str.concat("\u0000").getBytes(a.B);
            return new b(bytes, 2, bytes.length);
        }

        public static b b(long j10, ByteOrder byteOrder) {
            long[] jArr = {j10};
            ByteBuffer wrap = ByteBuffer.wrap(new byte[a.f27984s[4] * 1]);
            wrap.order(byteOrder);
            wrap.putInt((int) jArr[0]);
            return new b(wrap.array(), 4, 1);
        }

        public static b c(d dVar, ByteOrder byteOrder) {
            d[] dVarArr = {dVar};
            ByteBuffer wrap = ByteBuffer.wrap(new byte[a.f27984s[5] * 1]);
            wrap.order(byteOrder);
            d dVar2 = dVarArr[0];
            wrap.putInt((int) dVar2.f28013a);
            wrap.putInt((int) dVar2.f28014b);
            return new b(wrap.array(), 5, 1);
        }

        public static b d(int i10, ByteOrder byteOrder) {
            int[] iArr = {i10};
            ByteBuffer wrap = ByteBuffer.wrap(new byte[a.f27984s[3] * 1]);
            wrap.order(byteOrder);
            wrap.putShort((short) iArr[0]);
            return new b(wrap.array(), 3, 1);
        }

        public final double e(ByteOrder byteOrder) {
            Object h = h(byteOrder);
            if (h != null) {
                if (h instanceof String) {
                    return Double.parseDouble((String) h);
                }
                if (h instanceof long[]) {
                    if (((long[]) h).length == 1) {
                        return r5[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                }
                if (h instanceof int[]) {
                    if (((int[]) h).length == 1) {
                        return r5[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                }
                if (h instanceof double[]) {
                    double[] dArr = (double[]) h;
                    if (dArr.length == 1) {
                        return dArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                }
                if (h instanceof d[]) {
                    d[] dVarArr = (d[]) h;
                    if (dVarArr.length == 1) {
                        d dVar = dVarArr[0];
                        return dVar.f28013a / dVar.f28014b;
                    }
                    throw new NumberFormatException("There are more than one component");
                }
                throw new NumberFormatException("Couldn't find a double value");
            }
            throw new NumberFormatException("NULL can't be converted to a double value");
        }

        public final int f(ByteOrder byteOrder) {
            Object h = h(byteOrder);
            if (h != null) {
                if (h instanceof String) {
                    return Integer.parseInt((String) h);
                }
                if (h instanceof long[]) {
                    long[] jArr = (long[]) h;
                    if (jArr.length == 1) {
                        return (int) jArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                }
                if (h instanceof int[]) {
                    int[] iArr = (int[]) h;
                    if (iArr.length == 1) {
                        return iArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                }
                throw new NumberFormatException("Couldn't find a integer value");
            }
            throw new NumberFormatException("NULL can't be converted to a integer value");
        }

        public final String g(ByteOrder byteOrder) {
            Object h = h(byteOrder);
            if (h == null) {
                return null;
            }
            if (h instanceof String) {
                return (String) h;
            }
            StringBuilder sb2 = new StringBuilder();
            int i10 = 0;
            if (h instanceof long[]) {
                long[] jArr = (long[]) h;
                while (i10 < jArr.length) {
                    sb2.append(jArr[i10]);
                    i10++;
                    if (i10 != jArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (h instanceof int[]) {
                int[] iArr = (int[]) h;
                while (i10 < iArr.length) {
                    sb2.append(iArr[i10]);
                    i10++;
                    if (i10 != iArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (h instanceof double[]) {
                double[] dArr = (double[]) h;
                while (i10 < dArr.length) {
                    sb2.append(dArr[i10]);
                    i10++;
                    if (i10 != dArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (!(h instanceof d[])) {
                return null;
            }
            d[] dVarArr = (d[]) h;
            while (i10 < dVarArr.length) {
                sb2.append(dVarArr[i10].f28013a);
                sb2.append('/');
                sb2.append(dVarArr[i10].f28014b);
                i10++;
                if (i10 != dVarArr.length) {
                    sb2.append(",");
                }
            }
            return sb2.toString();
        }

        /* JADX WARN: Can't wrap try/catch for region: R(9:89|(3:91|(2:92|(1:101)(2:94|(2:97|98)(1:96)))|(1:100))|102|(2:104|(6:113|114|115|116|117|118)(3:106|(2:108|109)(2:111|112)|110))|122|115|116|117|118) */
        /* JADX WARN: Code restructure failed: missing block: B:120:0x012a, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:121:0x012b, code lost:
        
            android.util.Log.e("ExifInterface", "IOException occurred while closing InputStream", r0);
         */
        /* JADX WARN: Not initialized variable reg: 4, insn: 0x0167: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:360), block:B:159:0x0167 */
        /* JADX WARN: Removed duplicated region for block: B:162:0x017f A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r15v23, types: [int[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r15v24, types: [long[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r15v25, types: [q1.a$d[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r15v26, types: [int[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r15v27, types: [int[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r15v28, types: [q1.a$d[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r15v29, types: [double[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r15v30, types: [double[], java.io.Serializable] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Serializable h(ByteOrder byteOrder) {
            C0377a c0377a;
            InputStream inputStream;
            byte b9;
            byte[] bArr;
            byte[] bArr2 = this.f28008c;
            InputStream inputStream2 = null;
            try {
                try {
                    c0377a = new C0377a(bArr2);
                    try {
                        c0377a.f28003b = byteOrder;
                        int i10 = this.f28006a;
                        boolean z10 = true;
                        int i11 = 0;
                        int i12 = this.f28007b;
                        switch (i10) {
                            case 1:
                            case 6:
                                if (bArr2.length == 1 && (b9 = bArr2[0]) >= 0 && b9 <= 1) {
                                    String str = new String(new char[]{(char) (b9 + 48)});
                                    try {
                                        c0377a.close();
                                    } catch (IOException e10) {
                                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e10);
                                    }
                                    return str;
                                }
                                String str2 = new String(bArr2, a.B);
                                try {
                                    c0377a.close();
                                } catch (IOException e11) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e11);
                                }
                                return str2;
                            case 2:
                            case 7:
                                if (i12 >= a.f27985t.length) {
                                    int i13 = 0;
                                    while (true) {
                                        bArr = a.f27985t;
                                        if (i13 < bArr.length) {
                                            if (bArr2[i13] != bArr[i13]) {
                                                z10 = false;
                                            } else {
                                                i13++;
                                            }
                                        }
                                    }
                                    if (z10) {
                                        i11 = bArr.length;
                                    }
                                }
                                StringBuilder sb2 = new StringBuilder();
                                while (i11 < i12) {
                                    byte b10 = bArr2[i11];
                                    if (b10 != 0) {
                                        if (b10 >= 32) {
                                            sb2.append((char) b10);
                                        } else {
                                            sb2.append('?');
                                        }
                                        i11++;
                                    } else {
                                        String sb3 = sb2.toString();
                                        c0377a.close();
                                        return sb3;
                                    }
                                }
                                String sb32 = sb2.toString();
                                c0377a.close();
                                return sb32;
                            case 3:
                                ?? r15 = new int[i12];
                                while (i11 < i12) {
                                    r15[i11] = c0377a.readUnsignedShort();
                                    i11++;
                                }
                                try {
                                    c0377a.close();
                                } catch (IOException e12) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e12);
                                }
                                return r15;
                            case 4:
                                ?? r152 = new long[i12];
                                while (i11 < i12) {
                                    r152[i11] = c0377a.readInt() & 4294967295L;
                                    i11++;
                                }
                                try {
                                    c0377a.close();
                                } catch (IOException e13) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e13);
                                }
                                return r152;
                            case 5:
                                ?? r153 = new d[i12];
                                while (i11 < i12) {
                                    r153[i11] = new d(c0377a.readInt() & 4294967295L, c0377a.readInt() & 4294967295L);
                                    i11++;
                                }
                                try {
                                    c0377a.close();
                                } catch (IOException e14) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e14);
                                }
                                return r153;
                            case 8:
                                ?? r154 = new int[i12];
                                while (i11 < i12) {
                                    r154[i11] = c0377a.readShort();
                                    i11++;
                                }
                                try {
                                    c0377a.close();
                                } catch (IOException e15) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e15);
                                }
                                return r154;
                            case 9:
                                ?? r155 = new int[i12];
                                while (i11 < i12) {
                                    r155[i11] = c0377a.readInt();
                                    i11++;
                                }
                                try {
                                    c0377a.close();
                                } catch (IOException e16) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e16);
                                }
                                return r155;
                            case 10:
                                ?? r156 = new d[i12];
                                while (i11 < i12) {
                                    r156[i11] = new d(c0377a.readInt(), c0377a.readInt());
                                    i11++;
                                }
                                try {
                                    c0377a.close();
                                } catch (IOException e17) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e17);
                                }
                                return r156;
                            case 11:
                                ?? r157 = new double[i12];
                                while (i11 < i12) {
                                    r157[i11] = c0377a.readFloat();
                                    i11++;
                                }
                                try {
                                    c0377a.close();
                                } catch (IOException e18) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e18);
                                }
                                return r157;
                            case 12:
                                ?? r158 = new double[i12];
                                while (i11 < i12) {
                                    r158[i11] = c0377a.readDouble();
                                    i11++;
                                }
                                try {
                                    c0377a.close();
                                } catch (IOException e19) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e19);
                                }
                                return r158;
                            default:
                                try {
                                    c0377a.close();
                                } catch (IOException e20) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e20);
                                }
                                return null;
                        }
                    } catch (IOException e21) {
                        e = e21;
                        Log.w("ExifInterface", "IOException occurred during reading a value", e);
                        if (c0377a != null) {
                            try {
                                c0377a.close();
                            } catch (IOException e22) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e22);
                            }
                        }
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    inputStream2 = inputStream;
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (IOException e23) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e23);
                        }
                    }
                    throw th;
                }
            } catch (IOException e24) {
                e = e24;
                c0377a = null;
            } catch (Throwable th3) {
                th = th3;
                if (inputStream2 != null) {
                }
                throw th;
            }
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("(");
            sb2.append(a.f27983r[this.f28006a]);
            sb2.append(", data length:");
            return f.k(sb2, this.f28008c.length, ")");
        }
    }

    /* compiled from: ExifInterface.java */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a, reason: collision with root package name */
        public final long f28013a;

        /* renamed from: b, reason: collision with root package name */
        public final long f28014b;

        public d(long j10, long j11) {
            if (j11 == 0) {
                this.f28013a = 0L;
                this.f28014b = 1L;
            } else {
                this.f28013a = j10;
                this.f28014b = j11;
            }
        }

        public final String toString() {
            return this.f28013a + "/" + this.f28014b;
        }
    }

    static {
        c[] cVarArr = {new c("NewSubfileType", 254, 4), new c("SubfileType", 255, 4), new c("ImageWidth", 256), new c("ImageLength", 257), new c("BitsPerSample", 258, 3), new c("Compression", 259, 3), new c("PhotometricInterpretation", 262, 3), new c("ImageDescription", 270, 2), new c("Make", 271, 2), new c("Model", 272, 2), new c("StripOffsets", 273), new c("Orientation", 274, 3), new c("SamplesPerPixel", 277, 3), new c("RowsPerStrip", 278), new c("StripByteCounts", 279), new c("XResolution", 282, 5), new c("YResolution", 283, 5), new c("PlanarConfiguration", 284, 3), new c("ResolutionUnit", 296, 3), new c("TransferFunction", 301, 3), new c("Software", 305, 2), new c("DateTime", 306, 2), new c("Artist", 315, 2), new c("WhitePoint", 318, 5), new c("PrimaryChromaticities", 319, 5), new c("SubIFDPointer", 330, 4), new c("JPEGInterchangeFormat", 513, 4), new c("JPEGInterchangeFormatLength", 514, 4), new c("YCbCrCoefficients", 529, 5), new c("YCbCrSubSampling", 530, 3), new c("YCbCrPositioning", 531, 3), new c("ReferenceBlackWhite", 532, 5), new c("Copyright", 33432, 2), new c("ExifIFDPointer", 34665, 4), new c("GPSInfoIFDPointer", 34853, 4), new c("SensorTopBorder", 4, 4), new c("SensorLeftBorder", 5, 4), new c("SensorBottomBorder", 6, 4), new c("SensorRightBorder", 7, 4), new c("ISO", 23, 3), new c("JpgFromRaw", 46, 7)};
        c[] cVarArr2 = {new c("ExposureTime", 33434, 5), new c("FNumber", 33437, 5), new c("ExposureProgram", 34850, 3), new c("SpectralSensitivity", 34852, 2), new c("PhotographicSensitivity", 34855, 3), new c("OECF", 34856, 7), new c("ExifVersion", 36864, 2), new c("DateTimeOriginal", 36867, 2), new c("DateTimeDigitized", 36868, 2), new c("ComponentsConfiguration", 37121, 7), new c("CompressedBitsPerPixel", 37122, 5), new c("ShutterSpeedValue", 37377, 10), new c("ApertureValue", 37378, 5), new c("BrightnessValue", 37379, 10), new c("ExposureBiasValue", 37380, 10), new c("MaxApertureValue", 37381, 5), new c("SubjectDistance", 37382, 5), new c("MeteringMode", 37383, 3), new c("LightSource", 37384, 3), new c("Flash", 37385, 3), new c("FocalLength", 37386, 5), new c("SubjectArea", 37396, 3), new c("MakerNote", 37500, 7), new c("UserComment", 37510, 7), new c("SubSecTime", 37520, 2), new c("SubSecTimeOriginal", 37521, 2), new c("SubSecTimeDigitized", 37522, 2), new c("FlashpixVersion", 40960, 7), new c("ColorSpace", 40961, 3), new c("PixelXDimension", 40962), new c("PixelYDimension", 40963), new c("RelatedSoundFile", 40964, 2), new c("InteroperabilityIFDPointer", 40965, 4), new c("FlashEnergy", 41483, 5), new c("SpatialFrequencyResponse", 41484, 7), new c("FocalPlaneXResolution", 41486, 5), new c("FocalPlaneYResolution", 41487, 5), new c("FocalPlaneResolutionUnit", 41488, 3), new c("SubjectLocation", 41492, 3), new c("ExposureIndex", 41493, 5), new c("SensingMethod", 41495, 3), new c("FileSource", 41728, 7), new c("SceneType", 41729, 7), new c("CFAPattern", 41730, 7), new c("CustomRendered", 41985, 3), new c("ExposureMode", 41986, 3), new c("WhiteBalance", 41987, 3), new c("DigitalZoomRatio", 41988, 5), new c("FocalLengthIn35mmFilm", 41989, 3), new c("SceneCaptureType", 41990, 3), new c("GainControl", 41991, 3), new c("Contrast", 41992, 3), new c("Saturation", 41993, 3), new c("Sharpness", 41994, 3), new c("DeviceSettingDescription", 41995, 7), new c("SubjectDistanceRange", 41996, 3), new c("ImageUniqueID", 42016, 2), new c("DNGVersion", 50706, 1), new c("DefaultCropSize", 50720)};
        c[] cVarArr3 = {new c("GPSVersionID", 0, 1), new c("GPSLatitudeRef", 1, 2), new c("GPSLatitude", 2, 5), new c("GPSLongitudeRef", 3, 2), new c("GPSLongitude", 4, 5), new c("GPSAltitudeRef", 5, 1), new c("GPSAltitude", 6, 5), new c("GPSTimeStamp", 7, 5), new c("GPSSatellites", 8, 2), new c("GPSStatus", 9, 2), new c("GPSMeasureMode", 10, 2), new c("GPSDOP", 11, 5), new c("GPSSpeedRef", 12, 2), new c("GPSSpeed", 13, 5), new c("GPSTrackRef", 14, 2), new c("GPSTrack", 15, 5), new c("GPSImgDirectionRef", 16, 2), new c("GPSImgDirection", 17, 5), new c("GPSMapDatum", 18, 2), new c("GPSDestLatitudeRef", 19, 2), new c("GPSDestLatitude", 20, 5), new c("GPSDestLongitudeRef", 21, 2), new c("GPSDestLongitude", 22, 5), new c("GPSDestBearingRef", 23, 2), new c("GPSDestBearing", 24, 5), new c("GPSDestDistanceRef", 25, 2), new c("GPSDestDistance", 26, 5), new c("GPSProcessingMethod", 27, 7), new c("GPSAreaInformation", 28, 7), new c("GPSDateStamp", 29, 2), new c("GPSDifferential", 30, 3)};
        c[] cVarArr4 = {new c("InteroperabilityIndex", 1, 2)};
        c[] cVarArr5 = {new c("NewSubfileType", 254, 4), new c("SubfileType", 255, 4), new c("ThumbnailImageWidth", 256), new c("ThumbnailImageLength", 257), new c("BitsPerSample", 258, 3), new c("Compression", 259, 3), new c("PhotometricInterpretation", 262, 3), new c("ImageDescription", 270, 2), new c("Make", 271, 2), new c("Model", 272, 2), new c("StripOffsets", 273), new c("Orientation", 274, 3), new c("SamplesPerPixel", 277, 3), new c("RowsPerStrip", 278), new c("StripByteCounts", 279), new c("XResolution", 282, 5), new c("YResolution", 283, 5), new c("PlanarConfiguration", 284, 3), new c("ResolutionUnit", 296, 3), new c("TransferFunction", 301, 3), new c("Software", 305, 2), new c("DateTime", 306, 2), new c("Artist", 315, 2), new c("WhitePoint", 318, 5), new c("PrimaryChromaticities", 319, 5), new c("SubIFDPointer", 330, 4), new c("JPEGInterchangeFormat", 513, 4), new c("JPEGInterchangeFormatLength", 514, 4), new c("YCbCrCoefficients", 529, 5), new c("YCbCrSubSampling", 530, 3), new c("YCbCrPositioning", 531, 3), new c("ReferenceBlackWhite", 532, 5), new c("Copyright", 33432, 2), new c("ExifIFDPointer", 34665, 4), new c("GPSInfoIFDPointer", 34853, 4), new c("DNGVersion", 50706, 1), new c("DefaultCropSize", 50720)};
        u = new c("StripOffsets", 273, 3);
        f27986v = new c[][]{cVarArr, cVarArr2, cVarArr3, cVarArr4, cVarArr5, cVarArr, new c[]{new c("ThumbnailImage", 256, 7), new c("CameraSettingsIFDPointer", 8224, 4), new c("ImageProcessingIFDPointer", 8256, 4)}, new c[]{new c("PreviewImageStart", 257, 4), new c("PreviewImageLength", 258, 4)}, new c[]{new c("AspectFrame", 4371, 3)}, new c[]{new c("ColorSpace", 55, 3)}};
        f27987w = new c[]{new c("SubIFDPointer", 330, 4), new c("ExifIFDPointer", 34665, 4), new c("GPSInfoIFDPointer", 34853, 4), new c("InteroperabilityIFDPointer", 40965, 4), new c("CameraSettingsIFDPointer", 8224, 1), new c("ImageProcessingIFDPointer", 8256, 1)};
        f27988x = new HashMap[10];
        f27989y = new HashMap[10];
        f27990z = new HashSet<>(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        A = new HashMap<>();
        Charset forName = Charset.forName("US-ASCII");
        B = forName;
        C = "Exif\u0000\u0000".getBytes(forName);
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss").setTimeZone(TimeZone.getTimeZone("UTC"));
        int i10 = 0;
        while (true) {
            c[][] cVarArr6 = f27986v;
            if (i10 < cVarArr6.length) {
                f27988x[i10] = new HashMap<>();
                f27989y[i10] = new HashMap<>();
                for (c cVar : cVarArr6[i10]) {
                    f27988x[i10].put(Integer.valueOf(cVar.f28009a), cVar);
                    f27989y[i10].put(cVar.f28010b, cVar);
                }
                i10++;
            } else {
                HashMap<Integer, Integer> hashMap = A;
                c[] cVarArr7 = f27987w;
                hashMap.put(Integer.valueOf(cVarArr7[0].f28009a), 5);
                hashMap.put(Integer.valueOf(cVarArr7[1].f28009a), 1);
                hashMap.put(Integer.valueOf(cVarArr7[2].f28009a), 2);
                hashMap.put(Integer.valueOf(cVarArr7[3].f28009a), 3);
                hashMap.put(Integer.valueOf(cVarArr7[4].f28009a), 7);
                hashMap.put(Integer.valueOf(cVarArr7[5].f28009a), 8);
                Pattern.compile(".*[1-9].*");
                Pattern.compile("^([0-9][0-9]):([0-9][0-9]):([0-9][0-9])$");
                return;
            }
        }
    }

    public a(@NonNull InputStream inputStream) {
        c[][] cVarArr = f27986v;
        this.f27993c = new HashMap[cVarArr.length];
        this.f27994d = new HashSet(cVarArr.length);
        this.f27995e = ByteOrder.BIG_ENDIAN;
        if (inputStream != null) {
            if (inputStream instanceof AssetManager.AssetInputStream) {
                this.f27991a = (AssetManager.AssetInputStream) inputStream;
            } else {
                this.f27991a = null;
            }
            for (int i10 = 0; i10 < cVarArr.length; i10++) {
                try {
                    this.f27993c[i10] = new HashMap<>();
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    a();
                    throw th2;
                }
            }
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.f27992b = f(bufferedInputStream);
            C0377a c0377a = new C0377a(bufferedInputStream);
            switch (this.f27992b) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 5:
                case 6:
                case 8:
                case 11:
                    i(c0377a);
                    break;
                case 4:
                    e(c0377a, 0, 0);
                    break;
                case 7:
                    g(c0377a);
                    break;
                case 9:
                    h(c0377a);
                    break;
                case 10:
                    j(c0377a);
                    break;
            }
            p(c0377a);
            a();
            return;
        }
        throw new IllegalArgumentException("inputStream cannot be null");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long[] b(Serializable serializable) {
        if (serializable instanceof int[]) {
            int[] iArr = (int[]) serializable;
            long[] jArr = new long[iArr.length];
            for (int i10 = 0; i10 < iArr.length; i10++) {
                jArr[i10] = iArr[i10];
            }
            return jArr;
        }
        if (serializable instanceof long[]) {
            return (long[]) serializable;
        }
        return null;
    }

    public static ByteOrder n(C0377a c0377a) {
        short readShort = c0377a.readShort();
        if (readShort != 18761) {
            if (readShort == 19789) {
                return ByteOrder.BIG_ENDIAN;
            }
            throw new IOException("Invalid byte order: " + Integer.toHexString(readShort));
        }
        return ByteOrder.LITTLE_ENDIAN;
    }

    public final void a() {
        String c10 = c("DateTimeOriginal");
        HashMap<String, b>[] hashMapArr = this.f27993c;
        if (c10 != null && c("DateTime") == null) {
            hashMapArr[0].put("DateTime", b.a(c10));
        }
        if (c("ImageWidth") == null) {
            hashMapArr[0].put("ImageWidth", b.b(0L, this.f27995e));
        }
        if (c("ImageLength") == null) {
            hashMapArr[0].put("ImageLength", b.b(0L, this.f27995e));
        }
        if (c("Orientation") == null) {
            hashMapArr[0].put("Orientation", b.b(0L, this.f27995e));
        }
        if (c("LightSource") == null) {
            hashMapArr[1].put("LightSource", b.b(0L, this.f27995e));
        }
    }

    public final String c(@NonNull String str) {
        b d5 = d(str);
        if (d5 != null) {
            if (!f27990z.contains(str)) {
                return d5.g(this.f27995e);
            }
            if (str.equals("GPSTimeStamp")) {
                int i10 = d5.f28006a;
                if (i10 != 5 && i10 != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + i10);
                    return null;
                }
                d[] dVarArr = (d[]) d5.h(this.f27995e);
                if (dVarArr != null && dVarArr.length == 3) {
                    d dVar = dVarArr[0];
                    d dVar2 = dVarArr[1];
                    d dVar3 = dVarArr[2];
                    return String.format("%02d:%02d:%02d", Integer.valueOf((int) (((float) dVar.f28013a) / ((float) dVar.f28014b))), Integer.valueOf((int) (((float) dVar2.f28013a) / ((float) dVar2.f28014b))), Integer.valueOf((int) (((float) dVar3.f28013a) / ((float) dVar3.f28014b))));
                }
                Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(dVarArr));
                return null;
            }
            try {
                return Double.toString(d5.e(this.f27995e));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public final b d(@NonNull String str) {
        if ("ISOSpeedRatings".equals(str)) {
            str = "PhotographicSensitivity";
        }
        for (int i10 = 0; i10 < f27986v.length; i10++) {
            b bVar = this.f27993c[i10].get(str);
            if (bVar != null) {
                return bVar;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x0115, code lost:
    
        r10.f28003b = r9.f27995e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0119, code lost:
    
        return;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:18:0x0048. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:19:0x004b. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:20:0x004e. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:21:0x0051. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0056 A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(C0377a c0377a, int i10, int i11) {
        c0377a.f28003b = ByteOrder.BIG_ENDIAN;
        c0377a.a(i10);
        byte readByte = c0377a.readByte();
        if (readByte == -1) {
            int i12 = i10 + 1;
            if (c0377a.readByte() == -40) {
                int i13 = i12 + 1;
                while (true) {
                    byte readByte2 = c0377a.readByte();
                    if (readByte2 == -1) {
                        byte readByte3 = c0377a.readByte();
                        int i14 = i13 + 1 + 1;
                        if (readByte3 != -39 && readByte3 != -38) {
                            int readUnsignedShort = c0377a.readUnsignedShort() - 2;
                            int i15 = i14 + 2;
                            if (readUnsignedShort >= 0) {
                                if (readByte3 != -31) {
                                    HashMap<String, b>[] hashMapArr = this.f27993c;
                                    if (readByte3 != -2) {
                                        switch (readByte3) {
                                            default:
                                                switch (readByte3) {
                                                    default:
                                                        switch (readByte3) {
                                                            default:
                                                                switch (readByte3) {
                                                                }
                                                            case -55:
                                                            case -54:
                                                            case -53:
                                                                if (c0377a.skipBytes(1) == 1) {
                                                                    hashMapArr[i11].put("ImageLength", b.b(c0377a.readUnsignedShort(), this.f27995e));
                                                                    hashMapArr[i11].put("ImageWidth", b.b(c0377a.readUnsignedShort(), this.f27995e));
                                                                    readUnsignedShort -= 5;
                                                                    break;
                                                                } else {
                                                                    throw new IOException("Invalid SOFx");
                                                                }
                                                        }
                                                    case -59:
                                                    case -58:
                                                    case -57:
                                                        break;
                                                }
                                            case -64:
                                            case -63:
                                            case -62:
                                            case -61:
                                                break;
                                        }
                                    } else {
                                        byte[] bArr = new byte[readUnsignedShort];
                                        if (c0377a.read(bArr) == readUnsignedShort) {
                                            if (c("UserComment") == null) {
                                                hashMapArr[1].put("UserComment", b.a(new String(bArr, B)));
                                            }
                                            readUnsignedShort = 0;
                                        } else {
                                            throw new IOException("Invalid exif");
                                        }
                                    }
                                } else if (readUnsignedShort >= 6) {
                                    byte[] bArr2 = new byte[6];
                                    if (c0377a.read(bArr2) == 6) {
                                        i15 += 6;
                                        readUnsignedShort -= 6;
                                        if (Arrays.equals(bArr2, C)) {
                                            if (readUnsignedShort > 0) {
                                                this.f27996f = i15;
                                                byte[] bArr3 = new byte[readUnsignedShort];
                                                if (c0377a.read(bArr3) == readUnsignedShort) {
                                                    i15 += readUnsignedShort;
                                                    C0377a c0377a2 = new C0377a(bArr3);
                                                    m(c0377a2, readUnsignedShort);
                                                    o(c0377a2, i11);
                                                    readUnsignedShort = 0;
                                                } else {
                                                    throw new IOException("Invalid exif");
                                                }
                                            } else {
                                                throw new IOException("Invalid exif");
                                            }
                                        }
                                    } else {
                                        throw new IOException("Invalid exif");
                                    }
                                }
                                if (readUnsignedShort >= 0) {
                                    if (c0377a.skipBytes(readUnsignedShort) == readUnsignedShort) {
                                        i13 = i15 + readUnsignedShort;
                                    } else {
                                        throw new IOException("Invalid JPEG segment");
                                    }
                                } else {
                                    throw new IOException("Invalid length");
                                }
                            } else {
                                throw new IOException("Invalid length");
                            }
                        }
                    } else {
                        throw new IOException("Invalid marker:" + Integer.toHexString(readByte2 & 255));
                    }
                }
            } else {
                throw new IOException("Invalid marker: " + Integer.toHexString(readByte & 255));
            }
        } else {
            throw new IOException("Invalid marker: " + Integer.toHexString(readByte & 255));
        }
    }

    public final int f(BufferedInputStream bufferedInputStream) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        int i10 = 0;
        while (true) {
            byte[] bArr2 = f27980o;
            z10 = true;
            if (i10 < bArr2.length) {
                if (bArr[i10] != bArr2[i10]) {
                    z11 = false;
                    break;
                }
                i10++;
            } else {
                z11 = true;
                break;
            }
        }
        if (z11) {
            return 4;
        }
        byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
        int i11 = 0;
        while (true) {
            if (i11 < bytes.length) {
                if (bArr[i11] != bytes[i11]) {
                    z12 = false;
                    break;
                }
                i11++;
            } else {
                z12 = true;
                break;
            }
        }
        if (z12) {
            return 9;
        }
        C0377a c0377a = new C0377a(bArr);
        ByteOrder n10 = n(c0377a);
        this.f27995e = n10;
        c0377a.f28003b = n10;
        short readShort = c0377a.readShort();
        c0377a.close();
        if (readShort != 20306 && readShort != 21330) {
            z13 = false;
        } else {
            z13 = true;
        }
        if (z13) {
            return 7;
        }
        C0377a c0377a2 = new C0377a(bArr);
        ByteOrder n11 = n(c0377a2);
        this.f27995e = n11;
        c0377a2.f28003b = n11;
        short readShort2 = c0377a2.readShort();
        c0377a2.close();
        if (readShort2 != 85) {
            z10 = false;
        }
        if (!z10) {
            return 0;
        }
        return 10;
    }

    public final void g(C0377a c0377a) {
        int i10;
        int i11;
        i(c0377a);
        HashMap<String, b>[] hashMapArr = this.f27993c;
        b bVar = hashMapArr[1].get("MakerNote");
        if (bVar != null) {
            C0377a c0377a2 = new C0377a(bVar.f28008c);
            c0377a2.f28003b = this.f27995e;
            byte[] bArr = f27981p;
            byte[] bArr2 = new byte[bArr.length];
            c0377a2.readFully(bArr2);
            c0377a2.a(0L);
            byte[] bArr3 = f27982q;
            byte[] bArr4 = new byte[bArr3.length];
            c0377a2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                c0377a2.a(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                c0377a2.a(12L);
            }
            o(c0377a2, 6);
            b bVar2 = hashMapArr[7].get("PreviewImageStart");
            b bVar3 = hashMapArr[7].get("PreviewImageLength");
            if (bVar2 != null && bVar3 != null) {
                hashMapArr[5].put("JPEGInterchangeFormat", bVar2);
                hashMapArr[5].put("JPEGInterchangeFormatLength", bVar3);
            }
            b bVar4 = hashMapArr[8].get("AspectFrame");
            if (bVar4 != null) {
                int[] iArr = (int[]) bVar4.h(this.f27995e);
                if (iArr != null && iArr.length == 4) {
                    int i12 = iArr[2];
                    int i13 = iArr[0];
                    if (i12 > i13 && (i10 = iArr[3]) > (i11 = iArr[1])) {
                        int i14 = (i12 - i13) + 1;
                        int i15 = (i10 - i11) + 1;
                        if (i14 < i15) {
                            int i16 = i14 + i15;
                            i15 = i16 - i15;
                            i14 = i16 - i15;
                        }
                        b d5 = b.d(i14, this.f27995e);
                        b d10 = b.d(i15, this.f27995e);
                        hashMapArr[0].put("ImageWidth", d5);
                        hashMapArr[0].put("ImageLength", d10);
                        return;
                    }
                    return;
                }
                Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
            }
        }
    }

    public final void h(C0377a c0377a) {
        c0377a.skipBytes(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        c0377a.read(bArr);
        c0377a.skipBytes(4);
        c0377a.read(bArr2);
        int i10 = ByteBuffer.wrap(bArr).getInt();
        int i11 = ByteBuffer.wrap(bArr2).getInt();
        e(c0377a, i10, 5);
        c0377a.a(i11);
        c0377a.f28003b = ByteOrder.BIG_ENDIAN;
        int readInt = c0377a.readInt();
        for (int i12 = 0; i12 < readInt; i12++) {
            int readUnsignedShort = c0377a.readUnsignedShort();
            int readUnsignedShort2 = c0377a.readUnsignedShort();
            if (readUnsignedShort == u.f28009a) {
                short readShort = c0377a.readShort();
                short readShort2 = c0377a.readShort();
                b d5 = b.d(readShort, this.f27995e);
                b d10 = b.d(readShort2, this.f27995e);
                HashMap<String, b>[] hashMapArr = this.f27993c;
                hashMapArr[0].put("ImageLength", d5);
                hashMapArr[0].put("ImageWidth", d10);
                return;
            }
            c0377a.skipBytes(readUnsignedShort2);
        }
    }

    public final void i(C0377a c0377a) {
        b bVar;
        m(c0377a, c0377a.available());
        o(c0377a, 0);
        r(c0377a, 0);
        r(c0377a, 5);
        r(c0377a, 4);
        q(0, 5);
        q(0, 4);
        q(5, 4);
        HashMap<String, b>[] hashMapArr = this.f27993c;
        b bVar2 = hashMapArr[1].get("PixelXDimension");
        b bVar3 = hashMapArr[1].get("PixelYDimension");
        if (bVar2 != null && bVar3 != null) {
            hashMapArr[0].put("ImageWidth", bVar2);
            hashMapArr[0].put("ImageLength", bVar3);
        }
        if (hashMapArr[4].isEmpty() && l(hashMapArr[5])) {
            hashMapArr[4] = hashMapArr[5];
            hashMapArr[5] = new HashMap<>();
        }
        if (!l(hashMapArr[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        if (this.f27992b == 8 && (bVar = hashMapArr[1].get("MakerNote")) != null) {
            C0377a c0377a2 = new C0377a(bVar.f28008c);
            c0377a2.f28003b = this.f27995e;
            c0377a2.a(6L);
            o(c0377a2, 9);
            b bVar4 = hashMapArr[9].get("ColorSpace");
            if (bVar4 != null) {
                hashMapArr[1].put("ColorSpace", bVar4);
            }
        }
    }

    public final void j(C0377a c0377a) {
        i(c0377a);
        HashMap<String, b>[] hashMapArr = this.f27993c;
        if (hashMapArr[0].get("JpgFromRaw") != null) {
            e(c0377a, this.f27999j, 5);
        }
        b bVar = hashMapArr[0].get("ISO");
        b bVar2 = hashMapArr[1].get("PhotographicSensitivity");
        if (bVar != null && bVar2 == null) {
            hashMapArr[1].put("PhotographicSensitivity", bVar);
        }
    }

    public final void k(C0377a c0377a, HashMap hashMap) {
        int i10;
        b bVar = (b) hashMap.get("JPEGInterchangeFormat");
        b bVar2 = (b) hashMap.get("JPEGInterchangeFormatLength");
        if (bVar != null && bVar2 != null) {
            int f10 = bVar.f(this.f27995e);
            int min = Math.min(bVar2.f(this.f27995e), c0377a.available() - f10);
            int i11 = this.f27992b;
            if (i11 != 4 && i11 != 9 && i11 != 10) {
                if (i11 == 7) {
                    i10 = this.f27997g;
                }
                if (f10 <= 0 && min > 0 && this.f27991a == null) {
                    c0377a.a(f10);
                    c0377a.readFully(new byte[min]);
                    return;
                }
                return;
            }
            i10 = this.f27996f;
            f10 += i10;
            if (f10 <= 0) {
            }
        }
    }

    public final boolean l(HashMap hashMap) {
        b bVar = (b) hashMap.get("ImageLength");
        b bVar2 = (b) hashMap.get("ImageWidth");
        if (bVar != null && bVar2 != null) {
            int f10 = bVar.f(this.f27995e);
            int f11 = bVar2.f(this.f27995e);
            if (f10 <= 512 && f11 <= 512) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void m(C0377a c0377a, int i10) {
        ByteOrder n10 = n(c0377a);
        this.f27995e = n10;
        c0377a.f28003b = n10;
        int readUnsignedShort = c0377a.readUnsignedShort();
        int i11 = this.f27992b;
        if (i11 != 7 && i11 != 10 && readUnsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(readUnsignedShort));
        }
        int readInt = c0377a.readInt();
        if (readInt >= 8 && readInt < i10) {
            int i12 = readInt - 8;
            if (i12 > 0 && c0377a.skipBytes(i12) != i12) {
                throw new IOException(x.f("Couldn't jump to first Ifd: ", i12));
            }
            return;
        }
        throw new IOException(x.f("Invalid first Ifd offset: ", readInt));
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x012b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(C0377a c0377a, int i10) {
        HashMap<String, b>[] hashMapArr;
        short s10;
        HashSet hashSet;
        short s11;
        int i11;
        int i12;
        boolean z10;
        long j10;
        boolean z11;
        int i13;
        int i14;
        HashMap<String, b>[] hashMapArr2;
        int i15;
        int i16;
        HashSet hashSet2;
        int readUnsignedShort;
        long j11;
        long j12;
        int i17 = i10;
        Integer valueOf = Integer.valueOf(c0377a.f28005d);
        HashSet hashSet3 = this.f27994d;
        hashSet3.add(valueOf);
        int i18 = c0377a.f28005d + 2;
        int i19 = c0377a.f28004c;
        if (i18 > i19) {
            return;
        }
        short readShort = c0377a.readShort();
        if ((readShort * 12) + c0377a.f28005d <= i19 && readShort > 0) {
            short s12 = 0;
            while (true) {
                hashMapArr = this.f27993c;
                if (s12 >= readShort) {
                    break;
                }
                int readUnsignedShort2 = c0377a.readUnsignedShort();
                int readUnsignedShort3 = c0377a.readUnsignedShort();
                int readInt = c0377a.readInt();
                long j13 = c0377a.f28005d + 4;
                c cVar = f27988x[i17].get(Integer.valueOf(readUnsignedShort2));
                if (cVar == null) {
                    s10 = readShort;
                    Log.w("ExifInterface", "Skip the tag entry since tag number is not defined: " + readUnsignedShort2);
                    hashSet = hashSet3;
                    s11 = s12;
                    i11 = readUnsignedShort2;
                    i12 = i19;
                } else {
                    s10 = readShort;
                    if (readUnsignedShort3 > 0) {
                        if (readUnsignedShort3 < f27984s.length) {
                            int i20 = cVar.f28011c;
                            s11 = s12;
                            if (i20 != 7 && readUnsignedShort3 != 7 && i20 != readUnsignedShort3 && (i13 = cVar.f28012d) != readUnsignedShort3) {
                                hashSet = hashSet3;
                                if (((i20 != 4 && i13 != 4) || readUnsignedShort3 != 3) && (((i20 != 9 && i13 != 9) || readUnsignedShort3 != 8) && ((i20 != 12 && i13 != 12) || readUnsignedShort3 != 11))) {
                                    z10 = false;
                                    if (z10) {
                                        Log.w("ExifInterface", "Skip the tag entry since data format (" + f27983r[readUnsignedShort3] + ") is unexpected for tag: " + cVar.f28010b);
                                        i12 = i19;
                                        i11 = readUnsignedShort2;
                                    } else {
                                        i12 = i19;
                                        if (readUnsignedShort3 == 7) {
                                            readUnsignedShort3 = i20;
                                        }
                                        i11 = readUnsignedShort2;
                                        int i21 = readUnsignedShort3;
                                        j10 = readInt * r3[readUnsignedShort3];
                                        if (j10 >= 0 && j10 <= 2147483647L) {
                                            readUnsignedShort3 = i21;
                                            z11 = true;
                                            if (!z11) {
                                            }
                                            hashSet2 = hashSet;
                                            i19 = i12;
                                            hashSet3 = hashSet2;
                                            readShort = s10;
                                            s12 = (short) (s11 + 1);
                                            i17 = i10;
                                        } else {
                                            Log.w("ExifInterface", "Skip the tag entry since the number of components is invalid: " + readInt);
                                            readUnsignedShort3 = i21;
                                            z11 = false;
                                            if (!z11) {
                                                c0377a.a(j13);
                                            } else {
                                                if (j10 > 4) {
                                                    int readInt2 = c0377a.readInt();
                                                    i15 = readUnsignedShort3;
                                                    int i22 = this.f27992b;
                                                    i14 = i11;
                                                    if (i22 == 7) {
                                                        if ("MakerNote".equals(cVar.f28010b)) {
                                                            this.f27997g = readInt2;
                                                        } else if (i17 == 6 && "ThumbnailImage".equals(cVar.f28010b)) {
                                                            this.h = readInt2;
                                                            this.f27998i = readInt;
                                                            b d5 = b.d(6, this.f27995e);
                                                            i16 = readInt;
                                                            b b9 = b.b(this.h, this.f27995e);
                                                            j12 = j13;
                                                            b b10 = b.b(this.f27998i, this.f27995e);
                                                            hashMapArr[4].put("Compression", d5);
                                                            hashMapArr[4].put("JPEGInterchangeFormat", b9);
                                                            hashMapArr[4].put("JPEGInterchangeFormatLength", b10);
                                                        }
                                                        j12 = j13;
                                                        i16 = readInt;
                                                    } else {
                                                        j12 = j13;
                                                        i16 = readInt;
                                                        if (i22 == 10 && "JpgFromRaw".equals(cVar.f28010b)) {
                                                            this.f27999j = readInt2;
                                                        }
                                                    }
                                                    long j14 = readInt2;
                                                    hashMapArr2 = hashMapArr;
                                                    if (j14 + j10 <= i12) {
                                                        c0377a.a(j14);
                                                        j13 = j12;
                                                    } else {
                                                        Log.w("ExifInterface", "Skip the tag entry since data offset is invalid: " + readInt2);
                                                        c0377a.a(j12);
                                                    }
                                                } else {
                                                    i14 = i11;
                                                    hashMapArr2 = hashMapArr;
                                                    i15 = readUnsignedShort3;
                                                    i16 = readInt;
                                                }
                                                Integer num = A.get(Integer.valueOf(i14));
                                                if (num != null) {
                                                    int i23 = i15;
                                                    if (i23 != 3) {
                                                        if (i23 != 4) {
                                                            if (i23 != 8) {
                                                                if (i23 != 9 && i23 != 13) {
                                                                    j11 = -1;
                                                                } else {
                                                                    readUnsignedShort = c0377a.readInt();
                                                                }
                                                            } else {
                                                                readUnsignedShort = c0377a.readShort();
                                                            }
                                                        } else {
                                                            j11 = c0377a.readInt() & 4294967295L;
                                                        }
                                                        if (j11 <= 0 && j11 < i12) {
                                                            hashSet2 = hashSet;
                                                            if (!hashSet2.contains(Integer.valueOf((int) j11))) {
                                                                c0377a.a(j11);
                                                                o(c0377a, num.intValue());
                                                            } else {
                                                                Log.w("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j11 + ")");
                                                            }
                                                        } else {
                                                            hashSet2 = hashSet;
                                                            Log.w("ExifInterface", "Skip jump into the IFD since its offset is invalid: " + j11);
                                                        }
                                                        c0377a.a(j13);
                                                    } else {
                                                        readUnsignedShort = c0377a.readUnsignedShort();
                                                    }
                                                    j11 = readUnsignedShort;
                                                    if (j11 <= 0) {
                                                    }
                                                    hashSet2 = hashSet;
                                                    Log.w("ExifInterface", "Skip jump into the IFD since its offset is invalid: " + j11);
                                                    c0377a.a(j13);
                                                } else {
                                                    hashSet2 = hashSet;
                                                    byte[] bArr = new byte[(int) j10];
                                                    c0377a.readFully(bArr);
                                                    b bVar = new b(bArr, i15, i16);
                                                    hashMapArr2[i10].put(cVar.f28010b, bVar);
                                                    String str = cVar.f28010b;
                                                    if ("DNGVersion".equals(str)) {
                                                        this.f27992b = 3;
                                                    }
                                                    if ((("Make".equals(str) || "Model".equals(str)) && bVar.g(this.f27995e).contains("PENTAX")) || ("Compression".equals(str) && bVar.f(this.f27995e) == 65535)) {
                                                        this.f27992b = 8;
                                                    }
                                                    if (c0377a.f28005d != j13) {
                                                        c0377a.a(j13);
                                                    }
                                                }
                                                i19 = i12;
                                                hashSet3 = hashSet2;
                                                readShort = s10;
                                                s12 = (short) (s11 + 1);
                                                i17 = i10;
                                            }
                                            hashSet2 = hashSet;
                                            i19 = i12;
                                            hashSet3 = hashSet2;
                                            readShort = s10;
                                            s12 = (short) (s11 + 1);
                                            i17 = i10;
                                        }
                                    }
                                }
                            } else {
                                hashSet = hashSet3;
                            }
                            z10 = true;
                            if (z10) {
                            }
                        }
                    }
                    hashSet = hashSet3;
                    s11 = s12;
                    i11 = readUnsignedShort2;
                    i12 = i19;
                    Log.w("ExifInterface", "Skip the tag entry since data format is invalid: " + readUnsignedShort3);
                }
                j10 = 0;
                z11 = false;
                if (!z11) {
                }
                hashSet2 = hashSet;
                i19 = i12;
                hashSet3 = hashSet2;
                readShort = s10;
                s12 = (short) (s11 + 1);
                i17 = i10;
            }
            HashSet hashSet4 = hashSet3;
            int i24 = i19;
            if (c0377a.f28005d + 4 <= i24) {
                int readInt3 = c0377a.readInt();
                long j15 = readInt3;
                if (j15 > 0 && readInt3 < i24) {
                    if (!hashSet4.contains(Integer.valueOf(readInt3))) {
                        c0377a.a(j15);
                        if (hashMapArr[4].isEmpty()) {
                            o(c0377a, 4);
                            return;
                        } else {
                            if (hashMapArr[5].isEmpty()) {
                                o(c0377a, 5);
                                return;
                            }
                            return;
                        }
                    }
                    Log.w("ExifInterface", "Stop reading file since re-reading an IFD may cause an infinite loop: " + readInt3);
                    return;
                }
                Log.w("ExifInterface", "Stop reading file since a wrong offset may cause an infinite loop: " + readInt3);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x005e, code lost:
    
        if (java.util.Arrays.equals(r1, q1.a.f27979n) != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0066, code lost:
    
        if (java.util.Arrays.equals(r1, r5) != false) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p(C0377a c0377a) {
        HashMap<String, b> hashMap = this.f27993c[4];
        b bVar = hashMap.get("Compression");
        if (bVar != null) {
            int f10 = bVar.f(this.f27995e);
            boolean z10 = true;
            if (f10 != 1) {
                if (f10 != 6) {
                    if (f10 != 7) {
                        return;
                    }
                } else {
                    k(c0377a, hashMap);
                    return;
                }
            }
            b bVar2 = hashMap.get("BitsPerSample");
            if (bVar2 != null) {
                int[] iArr = (int[]) bVar2.h(this.f27995e);
                int[] iArr2 = f27978m;
                if (!Arrays.equals(iArr2, iArr)) {
                    if (this.f27992b == 3) {
                        b bVar3 = hashMap.get("PhotometricInterpretation");
                        if (bVar3 != null) {
                            int f11 = bVar3.f(this.f27995e);
                            if (f11 == 1) {
                            }
                            if (f11 == 6) {
                            }
                        }
                    }
                }
                if (!z10) {
                    b bVar4 = hashMap.get("StripOffsets");
                    b bVar5 = hashMap.get("StripByteCounts");
                    if (bVar4 != null && bVar5 != null) {
                        long[] b9 = b(bVar4.h(this.f27995e));
                        long[] b10 = b(bVar5.h(this.f27995e));
                        if (b9 == null) {
                            Log.w("ExifInterface", "stripOffsets should not be null.");
                            return;
                        }
                        if (b10 == null) {
                            Log.w("ExifInterface", "stripByteCounts should not be null.");
                            return;
                        }
                        long j10 = 0;
                        for (long j11 : b10) {
                            j10 += j11;
                        }
                        byte[] bArr = new byte[(int) j10];
                        int i10 = 0;
                        int i11 = 0;
                        for (int i12 = 0; i12 < b9.length; i12++) {
                            int i13 = (int) b9[i12];
                            int i14 = (int) b10[i12];
                            int i15 = i13 - i10;
                            if (i15 < 0) {
                                Log.d("ExifInterface", "Invalid strip offset value");
                            }
                            c0377a.a(i15);
                            int i16 = i10 + i15;
                            byte[] bArr2 = new byte[i14];
                            c0377a.read(bArr2);
                            i10 = i16 + i14;
                            System.arraycopy(bArr2, 0, bArr, i11, i14);
                            i11 += i14;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            z10 = false;
            if (!z10) {
            }
        } else {
            k(c0377a, hashMap);
        }
    }

    public final void q(int i10, int i11) {
        HashMap<String, b>[] hashMapArr = this.f27993c;
        if (!hashMapArr[i10].isEmpty() && !hashMapArr[i11].isEmpty()) {
            b bVar = hashMapArr[i10].get("ImageLength");
            b bVar2 = hashMapArr[i10].get("ImageWidth");
            b bVar3 = hashMapArr[i11].get("ImageLength");
            b bVar4 = hashMapArr[i11].get("ImageWidth");
            if (bVar != null && bVar2 != null && bVar3 != null && bVar4 != null) {
                int f10 = bVar.f(this.f27995e);
                int f11 = bVar2.f(this.f27995e);
                int f12 = bVar3.f(this.f27995e);
                int f13 = bVar4.f(this.f27995e);
                if (f10 < f12 && f11 < f13) {
                    HashMap<String, b> hashMap = hashMapArr[i10];
                    hashMapArr[i10] = hashMapArr[i11];
                    hashMapArr[i11] = hashMap;
                }
            }
        }
    }

    public final void r(C0377a c0377a, int i10) {
        b bVar;
        b d5;
        b d10;
        HashMap<String, b>[] hashMapArr = this.f27993c;
        b bVar2 = hashMapArr[i10].get("DefaultCropSize");
        b bVar3 = hashMapArr[i10].get("SensorTopBorder");
        b bVar4 = hashMapArr[i10].get("SensorLeftBorder");
        b bVar5 = hashMapArr[i10].get("SensorBottomBorder");
        b bVar6 = hashMapArr[i10].get("SensorRightBorder");
        if (bVar2 != null) {
            if (bVar2.f28006a == 5) {
                d[] dVarArr = (d[]) bVar2.h(this.f27995e);
                if (dVarArr != null && dVarArr.length == 2) {
                    d5 = b.c(dVarArr[0], this.f27995e);
                    d10 = b.c(dVarArr[1], this.f27995e);
                } else {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(dVarArr));
                    return;
                }
            } else {
                int[] iArr = (int[]) bVar2.h(this.f27995e);
                if (iArr != null && iArr.length == 2) {
                    d5 = b.d(iArr[0], this.f27995e);
                    d10 = b.d(iArr[1], this.f27995e);
                } else {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
            }
            hashMapArr[i10].put("ImageWidth", d5);
            hashMapArr[i10].put("ImageLength", d10);
            return;
        }
        if (bVar3 != null && bVar4 != null && bVar5 != null && bVar6 != null) {
            int f10 = bVar3.f(this.f27995e);
            int f11 = bVar5.f(this.f27995e);
            int f12 = bVar6.f(this.f27995e);
            int f13 = bVar4.f(this.f27995e);
            if (f11 > f10 && f12 > f13) {
                b d11 = b.d(f11 - f10, this.f27995e);
                b d12 = b.d(f12 - f13, this.f27995e);
                hashMapArr[i10].put("ImageLength", d11);
                hashMapArr[i10].put("ImageWidth", d12);
                return;
            }
            return;
        }
        b bVar7 = hashMapArr[i10].get("ImageLength");
        b bVar8 = hashMapArr[i10].get("ImageWidth");
        if ((bVar7 == null || bVar8 == null) && (bVar = hashMapArr[i10].get("JPEGInterchangeFormat")) != null) {
            e(c0377a, bVar.f(this.f27995e), i10);
        }
    }

    /* compiled from: ExifInterface.java */
    /* renamed from: q1.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0377a extends InputStream implements DataInput {

        /* renamed from: e, reason: collision with root package name */
        public static final ByteOrder f28000e = ByteOrder.LITTLE_ENDIAN;

        /* renamed from: f, reason: collision with root package name */
        public static final ByteOrder f28001f = ByteOrder.BIG_ENDIAN;

        /* renamed from: a, reason: collision with root package name */
        public final DataInputStream f28002a;

        /* renamed from: b, reason: collision with root package name */
        public ByteOrder f28003b;

        /* renamed from: c, reason: collision with root package name */
        public final int f28004c;

        /* renamed from: d, reason: collision with root package name */
        public int f28005d;

        public C0377a(InputStream inputStream) {
            this.f28003b = ByteOrder.BIG_ENDIAN;
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.f28002a = dataInputStream;
            int available = dataInputStream.available();
            this.f28004c = available;
            this.f28005d = 0;
            dataInputStream.mark(available);
        }

        public final void a(long j10) {
            int i10 = this.f28005d;
            if (i10 > j10) {
                this.f28005d = 0;
                DataInputStream dataInputStream = this.f28002a;
                dataInputStream.reset();
                dataInputStream.mark(this.f28004c);
            } else {
                j10 -= i10;
            }
            int i11 = (int) j10;
            if (skipBytes(i11) == i11) {
            } else {
                throw new IOException("Couldn't seek up to the byteCount");
            }
        }

        @Override // java.io.InputStream
        public final int available() {
            return this.f28002a.available();
        }

        @Override // java.io.InputStream
        public final int read() {
            this.f28005d++;
            return this.f28002a.read();
        }

        @Override // java.io.DataInput
        public final boolean readBoolean() {
            this.f28005d++;
            return this.f28002a.readBoolean();
        }

        @Override // java.io.DataInput
        public final byte readByte() {
            int i10 = this.f28005d + 1;
            this.f28005d = i10;
            if (i10 <= this.f28004c) {
                int read = this.f28002a.read();
                if (read >= 0) {
                    return (byte) read;
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public final char readChar() {
            this.f28005d += 2;
            return this.f28002a.readChar();
        }

        @Override // java.io.DataInput
        public final double readDouble() {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public final float readFloat() {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public final void readFully(byte[] bArr, int i10, int i11) {
            int i12 = this.f28005d + i11;
            this.f28005d = i12;
            if (i12 <= this.f28004c) {
                if (this.f28002a.read(bArr, i10, i11) != i11) {
                    throw new IOException("Couldn't read up to the length of buffer");
                }
                return;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public final int readInt() {
            int i10 = this.f28005d + 4;
            this.f28005d = i10;
            if (i10 <= this.f28004c) {
                DataInputStream dataInputStream = this.f28002a;
                int read = dataInputStream.read();
                int read2 = dataInputStream.read();
                int read3 = dataInputStream.read();
                int read4 = dataInputStream.read();
                if ((read | read2 | read3 | read4) >= 0) {
                    ByteOrder byteOrder = this.f28003b;
                    if (byteOrder == f28000e) {
                        return (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
                    }
                    if (byteOrder == f28001f) {
                        return (read << 24) + (read2 << 16) + (read3 << 8) + read4;
                    }
                    throw new IOException("Invalid byte order: " + this.f28003b);
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public final String readLine() {
            Log.d("ExifInterface", "Currently unsupported");
            return null;
        }

        @Override // java.io.DataInput
        public final long readLong() {
            int i10 = this.f28005d + 8;
            this.f28005d = i10;
            if (i10 <= this.f28004c) {
                DataInputStream dataInputStream = this.f28002a;
                int read = dataInputStream.read();
                int read2 = dataInputStream.read();
                int read3 = dataInputStream.read();
                int read4 = dataInputStream.read();
                int read5 = dataInputStream.read();
                int read6 = dataInputStream.read();
                int read7 = dataInputStream.read();
                int read8 = dataInputStream.read();
                if ((read | read2 | read3 | read4 | read5 | read6 | read7 | read8) >= 0) {
                    ByteOrder byteOrder = this.f28003b;
                    if (byteOrder == f28000e) {
                        return (read8 << 56) + (read7 << 48) + (read6 << 40) + (read5 << 32) + (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
                    }
                    if (byteOrder == f28001f) {
                        return (read << 56) + (read2 << 48) + (read3 << 40) + (read4 << 32) + (read5 << 24) + (read6 << 16) + (read7 << 8) + read8;
                    }
                    throw new IOException("Invalid byte order: " + this.f28003b);
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public final short readShort() {
            int i10 = this.f28005d + 2;
            this.f28005d = i10;
            if (i10 <= this.f28004c) {
                DataInputStream dataInputStream = this.f28002a;
                int read = dataInputStream.read();
                int read2 = dataInputStream.read();
                if ((read | read2) >= 0) {
                    ByteOrder byteOrder = this.f28003b;
                    if (byteOrder == f28000e) {
                        return (short) ((read2 << 8) + read);
                    }
                    if (byteOrder == f28001f) {
                        return (short) ((read << 8) + read2);
                    }
                    throw new IOException("Invalid byte order: " + this.f28003b);
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public final String readUTF() {
            this.f28005d += 2;
            return this.f28002a.readUTF();
        }

        @Override // java.io.DataInput
        public final int readUnsignedByte() {
            this.f28005d++;
            return this.f28002a.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public final int readUnsignedShort() {
            int i10 = this.f28005d + 2;
            this.f28005d = i10;
            if (i10 <= this.f28004c) {
                DataInputStream dataInputStream = this.f28002a;
                int read = dataInputStream.read();
                int read2 = dataInputStream.read();
                if ((read | read2) >= 0) {
                    ByteOrder byteOrder = this.f28003b;
                    if (byteOrder == f28000e) {
                        return (read2 << 8) + read;
                    }
                    if (byteOrder == f28001f) {
                        return (read << 8) + read2;
                    }
                    throw new IOException("Invalid byte order: " + this.f28003b);
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public final int skipBytes(int i10) {
            int min = Math.min(i10, this.f28004c - this.f28005d);
            int i11 = 0;
            while (i11 < min) {
                i11 += this.f28002a.skipBytes(min - i11);
            }
            this.f28005d += i11;
            return i11;
        }

        @Override // java.io.InputStream
        public final int read(byte[] bArr, int i10, int i11) {
            int read = this.f28002a.read(bArr, i10, i11);
            this.f28005d += read;
            return read;
        }

        @Override // java.io.DataInput
        public final void readFully(byte[] bArr) {
            int length = this.f28005d + bArr.length;
            this.f28005d = length;
            if (length <= this.f28004c) {
                if (this.f28002a.read(bArr, 0, bArr.length) != bArr.length) {
                    throw new IOException("Couldn't read up to the length of buffer");
                }
                return;
            }
            throw new EOFException();
        }

        public C0377a(byte[] bArr) {
            this(new ByteArrayInputStream(bArr));
        }
    }

    /* compiled from: ExifInterface.java */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a, reason: collision with root package name */
        public final int f28009a;

        /* renamed from: b, reason: collision with root package name */
        public final String f28010b;

        /* renamed from: c, reason: collision with root package name */
        public final int f28011c;

        /* renamed from: d, reason: collision with root package name */
        public final int f28012d;

        public c(String str, int i10, int i11) {
            this.f28010b = str;
            this.f28009a = i10;
            this.f28011c = i11;
            this.f28012d = -1;
        }

        public c(String str, int i10) {
            this.f28010b = str;
            this.f28009a = i10;
            this.f28011c = 3;
            this.f28012d = 4;
        }
    }
}
