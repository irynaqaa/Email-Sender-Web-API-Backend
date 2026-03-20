const { Given, When, Then } = require('cucumber');
const { suite } = require('../path/to/suite');

Given(/^a "([^"]*)" Session using "([^"]*)" protocol$/, function (sessionType, protocol) {
    this.session = suite.createSession(sessionType, protocol);
});

When(/^the user sets up startlocation to "([^"]*)"$/, function (startLocation) {
    this.session.setStartLocation(startLocation);
});

Then(/^the startlocation should be "([^"]*)"$/, function (expectedStartLocation) {
    const actualStartLocation = this.session.getStartLocation();
    if (expectedStartLocation === "") {
        expect(actualStartLocation).to.be.empty;
    } else {
        expect(actualStartLocation).to.equal(expectedStartLocation);
    }
});

When(/^the user sets up endlocation to "([^"]*)"$/, function (endLocation) {
    this.session.setEndLocation(endLocation);
});

Then(/^the endlocation should be "([^"]*)"$/, function (expectedEndLocation) {
    const actualEndLocation = this.session.getEndLocation();
    if (expectedEndLocation === "") {
        expect(actualEndLocation).to.be.empty;
    } else {
        expect(actualEndLocation).to.equal(expectedEndLocation);
    }
});

When(/^the user sets up dfov to "([^"]*)"$/, function (dfov) {
    this.session.setDfov(dfov);
});

Then(/^the dfov should be "([^"]*)"$/, function (expectedDfov) {
    const actualDfov = this.session.getDfov();
    if (expectedDfov === "") {
        expect(actualDfov).to.be.empty;
    } else {
        expect(actualDfov).to.equal(expectedDfov);
    }
});

When(/^the user sets up apcenter to "([^"]*)"$/, function (apcenter) {
    this.session.setApCenter(apcenter);
});

Then(/^the apcenter should be "([^"]*)"$/, function (expectedApCenter) {
    const actualApCenter = this.session.getApCenter();
    if (expectedApCenter === "") {
        expect(actualApCenter).to.be.empty;
    } else {
        expect(actualApCenter).to.equal(expectedApCenter);
    }
});

When(/^the user sets up rlcenter to "([^"]*)"$/, function (rlcenter) {
    this.session.setRlCenter(rlcenter);
});

Then(/^the rlcenter should be "([^"]*)"$/, function (expectedRlCenter) {
    const actualRlCenter = this.session.getRlCenter();
    if (expectedRlCenter === "") {
        expect(actualRlCenter).to.be.empty;
    } else {
        expect(actualRlCenter).to.equal(expectedRlCenter);
    }
});

When(/^the user sets up scaninterval to "([^"]*)"$/, function (scanInterval) {
    this.session.setScanInterval(scanInterval);
});

Then(/^the scaninterval should be "([^"]*)"$/, function (expectedScanInterval) {
    const actualScanInterval = this.session.getScanInterval();
    if (expectedScanInterval === "") {
        expect(actualScanInterval).to.be.empty;
    } else {
        expect(actualScanInterval).to.equal(expectedScanInterval);
    }
});

When(/^the user sets up requestedstart to "([^"]*)"$/, function (requestedStart) {
    this.session.setRequestedStart(requestedStart);
});

Then(/^the requestedstart should be "([^"]*)"$/, function (expectedRequestedStart) {
    const actualRequestedStart = this.session.getRequestedStart();
    expect(actualRequestedStart).to.equal(expectedRequestedStart);
});