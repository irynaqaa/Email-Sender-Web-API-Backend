package suite;

class Session {
    constructor(sessionType, protocol) {
        this.sessionType = sessionType;
        this.protocol = protocol;
        this.startLocation = '';
        this.endLocation = '';
        this.dfov = '';
        this.apCenter = '';
        this.rlCenter = '';
        this.scanInterval = '';
        this.requestedStart = '';
    }

    setStartLocation(location) {
        if (location.startsWith('S')) {
            this.startLocation = location.substring(1);
        } else {
            this.startLocation = '';
        }
    }

    getStartLocation() {
        return this.startLocation;
    }

    setEndLocation(location) {
        if (location.startsWith('S')) {
            this.endLocation = location.substring(1);
        } else if (location.startsWith('I')) {
            this.endLocation = '';
        } else {
            this.endLocation = location;
        }
    }

    getEndLocation() {
        return this.endLocation;
    }

    setDfov(dfov) {
        this.dfov = dfov;
    }

    getDfov() {
        return this.dfov;
    }

    setApCenter(apcenter) {
        if (apcenter.startsWith('A')) {
            this.apCenter = apcenter.substring(1);
        } else {
            this.apCenter = '';
        }
    }

    getApCenter() {
        return this.apCenter;
    }

    setRlCenter(rlcenter) {
        if (rlcenter.startsWith('R')) {
            this.rlCenter = rlcenter.substring(1);
        } else {
            this.rlCenter = '';
        }
    }

    getRlCenter() {
        return this.rlCenter;
    }

    setScanInterval(scanInterval) {
        this.scanInterval = scanInterval;
    }

    getScanInterval() {
        return this.scanInterval;
    }

    setRequestedStart(requestedStart) {
        if (requestedStart.startsWith('I')) {
            this.requestedStart = '-' + requestedStart.substring(1);
        } else {
            this.requestedStart = requestedStart;
        }
    }

    getRequestedStart() {
        return this.requestedStart;
    }
}

const suite = {
    session: null,

    createSession: function (sessionType, protocol) {
        this.session = new Session(sessionType, protocol);
        return this.session;
    }
};

module.exports = { suite };